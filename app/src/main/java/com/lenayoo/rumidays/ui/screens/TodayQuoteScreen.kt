package com.lenayoo.rumidays.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TodayQuoteScreen(
    onGoSaved: () -> Unit,
    onGoPaywall: () -> Unit
) {
    // TODO: 나중에 Repository에서 오늘의 문구 가져오기
    val quote = "Shine like your whole universe is yours."

    // TODO: 나중에 Billing/Entitlement로 교체
    var isPaidUser by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Today’s Rumi Word", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        Text("“$quote”", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    if (!isPaidUser) {
                        onGoPaywall()
                    } else {
                        saved = true // TODO 실제 저장 로직
                    }
                }
            ) {
                Text(if (saved) "Saved ❤️" else "Save ❤️")
            }

            OutlinedButton(onClick = onGoSaved) {
                Text("Saved List")
            }
        }

        Spacer(Modifier.height(16.dp))
        Text(
            text = if (isPaidUser) "Status: Paid" else "Status: Free",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(8.dp))
        TextButton(onClick = { isPaidUser = !isPaidUser }) {
            Text("DEV: Toggle Paid")
        }
    }
}
