package com.charnonproject.readingapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.charnonproject.readingapp.state.AppStateManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeScreen(manager: AppStateManager) {
    val token by manager.tokenFlow.collectAsState(initial = null)
    val themeMode by manager.themeFlow.collectAsState(initial = "system")

    Column {
        TopAppBar(title = { Text("ฉัน") })
        if (token == null) {
            ListItem(headlineContent = { Text("ยังไม่ได้ล็อกอิน") })
            Button(onClick = {
                CoroutineScope(Dispatchers.IO).launch {
                    manager.login("fake_token_123")
                }
            }) { Text("Login (Mock)") }
        } else {
            ListItem(headlineContent = { Text("เข้าสู่ระบบแล้ว") }, supportingContent = { Text("token: $token") })
            Button(onClick = {
                CoroutineScope(Dispatchers.IO).launch { manager.logout() }
            }) { Text("Logout") }
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("ธีมปัจจุบัน: $themeMode")
        Row {
            Button(onClick = { CoroutineScope(Dispatchers.IO).launch { manager.setTheme("light") } }) {
                Text("Light")
            }
            Button(onClick = { CoroutineScope(Dispatchers.IO).launch { manager.setTheme("dark") } }) {
                Text("Dark")
            }
            Button(onClick = { CoroutineScope(Dispatchers.IO).launch { manager.setTheme("system") } }) {
                Text("System")
            }
        }
        ListItem(headlineContent = { Text("เวลาการอ่านรวม") }, supportingContent = { Text("0 นาที") })
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        ListItem(headlineContent = { Text("เช็คอิน/รับของรางวัล (mock)") })
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        ListItem(headlineContent = { Text("การตั้งค่า") })
    }
}