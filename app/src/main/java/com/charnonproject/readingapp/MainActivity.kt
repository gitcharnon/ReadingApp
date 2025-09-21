package com.charnonproject.readingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import com.charnonproject.readingapp.ui.navigation.AppNav
import com.charnonproject.readingapp.ui.theme.ReadingAppTheme
import com.charnonproject.readingapp.util.Prefs
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = Prefs(this)
        enableEdgeToEdge()
        setContent {
            ReadingAppTheme {
                val scope = rememberCoroutineScope()
                val consent by prefs.consentOk.collectAsState(false)
                if (!consent) {
                    ConsentDialog(
                        onAccept = { scope.launch { prefs.setConsent(true) } },
                        onDeny = { finish() }
                    )
                } else {
                    AppNav()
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
        confirmButton = {
            Button(onClick = onAccept) { Text("ยอมรับและดำเนินการต่อ") }
        },
        dismissButton = {
            TextButton(onClick = onDeny) { Text("ไม่ยอมรับ") }
        }
    )
}
