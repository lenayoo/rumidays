package com.lenayoo.rumidays.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PaywallScreen(
    onClose: () -> Unit,
    onPurchased: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Save Your Words ✨", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onClose) { Text("Close") }
        }

        Spacer(Modifier.height(16.dp))
        Text("• Save unlimited quotes")
        Text("• Revisit anytime")
        Text("• Support this app 🤍")

        Spacer(Modifier.height(24.dp))
        Button(onClick = { onPurchased() }, modifier = Modifier.fillMaxWidth()) {
            Text("One-time Purchase (Stub)")
        }

        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { /* TODO restore */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Restore Purchase (Stub)")
        }
    }
}
