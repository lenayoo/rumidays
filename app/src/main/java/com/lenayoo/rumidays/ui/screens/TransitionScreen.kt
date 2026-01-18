package com.lenayoo.rumidays.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun TransitionScreen(onNext: () -> Unit) {
    // 900ms 정도 후 자동 이동 (나중에 애니메이션으로 교체)
    LaunchedEffect(Unit) {
        delay(900)
        onNext()
    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("✨ 🕌 ✨", style = MaterialTheme.typography.displaySmall)
    }
}
