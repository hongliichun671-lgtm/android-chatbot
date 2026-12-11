package com.example.androidchatbot.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.collectAsState
import kotlinx.coroutines.isCancelled

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Chat history area
        Spacer(Modifier.height(16.dp))
        if (uiState.value.isNotEmpty()) {
            Text(
                text = uiState.value,
                style = MaterialTheme.typography.body1,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Input field
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Message") }
            trailingIcon = { 
                if (input.isNotEmpty()) {
                    Button(
                        onClick = {
                            viewModel.sendPrompt(input)
                            input = ""
                        },
                        style = MaterialTheme.buttonStyle.copy(
                            contentPadding = androidx.compose.ui.unit.dp(4)
                        ){
                            Text("Send")
                        }
                    )
                }
            }
        )
    }
}