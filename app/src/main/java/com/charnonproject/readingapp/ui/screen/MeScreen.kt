package com.charnonproject.readingapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeScreen() {
    Column {
        TopAppBar(title = { Text("ฉัน") })
        ListItem(headlineContent = { Text("เวลาการอ่านรวม") }, supportingContent = { Text("0 นาที") })
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        ListItem(headlineContent = { Text("เช็คอิน/รับของรางวัล (mock)") })
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        ListItem(headlineContent = { Text("การตั้งค่า") })
    }
}