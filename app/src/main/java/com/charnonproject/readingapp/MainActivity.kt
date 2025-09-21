package com.charnonproject.readingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.charnonproject.readingapp.state.AppStateManager
import com.charnonproject.readingapp.ui.navigation.AppNav
import com.charnonproject.readingapp.ui.theme.AppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as ReadingApp
        val manager: AppStateManager = app.stateManager

        enableEdgeToEdge()
        setContent {
            val themeMode by manager.themeFlow.collectAsState(initial = "system")
            AppTheme(themeMode) {
                val consent by manager.consentFlow.collectAsState(initial = null)
                when (consent) {
                    null -> Surface(modifier = Modifier.fillMaxSize()) {}
                    true -> AppNav(manager)
                    false -> ConsentDialog(
                        onAccept = { lifecycleScope.launch { manager.setConsent(true) } },
                        onDeny = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
private fun ConsentDialog(onAccept: () -> Unit, onDeny: () -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text("อัปเดตนโยบายความเป็นส่วนตัว") },
        text = {
            Text("ตัวอย่างข้อความเพื่อการศึกษา: เราอัปเดตนโยบายเพื่ออธิบายวิธีเก็บ/ใช้ข้อมูลอย่างโปร่งใส ฯลฯ")
        },
        confirmButton = { Button(onClick = onAccept) { Text("ยอมรับและดำเนินการต่อ") } },
        dismissButton = { TextButton(onClick = onDeny) { Text("ไม่ยอมรับ") } }
    )
}
