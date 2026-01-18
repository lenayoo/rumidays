package com.lenayoo.rumidays.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SavedListScreen(
    onBack: () -> Unit,
    onOpenDetail: (String) -> Unit
) {
    // TODO 실제 저장 데이터로 교체
    val dummy = listOf(
        "1" to "You are brave.",
        "2" to "What you seek is seeking you."
    )

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Saved Words", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onBack) { Text("Back") }
        }

        Spacer(Modifier.height(12.dp))

        if (dummy.isEmpty()) {
            Text("No saved words yet 🌙")
            Text("Save the ones that speak to you.")
        } else {
            dummy.forEach { (id, text) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { onOpenDetail(id) }
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("✨", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        Text(text, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}
