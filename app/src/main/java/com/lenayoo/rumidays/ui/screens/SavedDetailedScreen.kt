package com.lenayoo.rumidays.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SavedDetailScreen(
    quoteId: String,
    onBack: () -> Unit
) {
    // TODO 실제 데이터에서 id로 조회
    val quoteText = remember(quoteId) { "You are brave." }

    var showDeleteDialog by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Saved Quote", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = onBack) { Text("Back") }
        }

        Spacer(Modifier.height(16.dp))
        Text("“$quoteText”", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(24.dp))
        Button(onClick = { showDeleteDialog = true }) {
            Text("Remove from saved ❤️")
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Remove this quote?") },
            text = { Text("Are you sure you want to remove this quote from saved list?") },
            confirmButton = {
                TextButton(onClick = {
                    // TODO delete 처리
                    showDeleteDialog = false
                    onBack()
                }) { Text("Yes") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("No") }
            }
        )
    }
}
