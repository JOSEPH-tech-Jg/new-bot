package tech.joseph.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tech.joseph.app.MainViewModel

@Composable
fun JosephApp(viewModel: MainViewModel) {
    val conv = viewModel.conversation.collectAsState()
    val isListening = viewModel.isListening.collectAsState()

    Surface(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(text = "Joseph - Your personal health care companion", modifier = Modifier.padding(8.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(conv.value) { turn ->
                    MessageRow(turn.role, turn.text)
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Icon(imageVector = Icons.Default.Mic, contentDescription = "Mic", modifier = Modifier
                    .size(56.dp)
                    .clickable { viewModel.onMicPressed() }
                )

                Spacer(modifier = Modifier.width(12.dp))

                if (isListening.value) CircularProgressIndicator() else Button(onClick = { viewModel.onEmergencyPressed() }) {
                    Text(text = "Emergency")
                }
            }
        }
    }
}

@Composable
fun MessageRow(role: String, text: String) {
    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (role == "user") Arrangement.End else Arrangement.Start) {
        Box(modifier = Modifier
            .background(androidx.compose.ui.graphics.Color(0xFFEFEFEF))
            .padding(12.dp)) {
            Column {
                Text(text = if (role == "user") "You" else "Joseph")
                Text(text = text)
            }
        }
    }
}
