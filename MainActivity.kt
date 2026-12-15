
package com.adeel.qariyasirdosari

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                QuranHomeScreen()
            }
        }
    }
}

@Composable
fun QuranHomeScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(35.dp))

            Text(
                text = "القرآن الكريم",
                fontSize = 36.sp
            )

            Text(
                text = "QARI YASIR AL-DOSARI",
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text("Assalamu Alaikum", fontSize = 20.sp)

            Spacer(modifier = Modifier.height(25.dp))

            Button(onClick = { selectedTab = 0 }) {
                Text("Holy Quran")
            }

            Button(onClick = { selectedTab = 1 }) {
                Text("Audio Tilawat")
            }

            Button(onClick = { selectedTab = 2 }) {
                Text("Tasbeeh")
            }

            Spacer(modifier = Modifier.height(25.dp))

            when (selectedTab) {
                0 -> Text("Read the Holy Quran")
                1 -> Text("Qari Yasir Al-Dosari Audio")
                2 -> Text("Digital Tasbeeh")
            }
        }
    }
}
