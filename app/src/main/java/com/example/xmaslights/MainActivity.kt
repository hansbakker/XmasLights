package com.example.xmaslights

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // This is the background of our app
            Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF0B2B11)) {
                XmasControlScreen()
            }
        }
    }
}

@Composable
fun XmasControlScreen() {
    val scope = rememberCoroutineScope()
    // Your specific endpoint
    val url = "http://192.168.87.217/zbc?eui64=84DF0C0010000036&ep=1&cl=6&cmd=2"

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎄 Xmas Lights", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(50.dp))

        // This is your big Toggle Button
        Button(
            onClick = {
                // This part runs the network command in the background
                scope.launch { sendCommand(url) }
            },
            modifier = Modifier.size(200.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD42426))
        ) {
            Text("TOGGLE", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// This is the "Engine" that sends the command to your lights
suspend fun sendCommand(urlString: String) {
    withContext(Dispatchers.IO) {
        try {
            val url = URL(urlString)
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 2000
            connection.responseCode // This "wakes up" the URL
            connection.disconnect()
        } catch (e: Exception) {
            // If it fails, it just won't do anything
        }
    }
}