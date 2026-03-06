package com.example.teste2026

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
    onNavigateToHistory: () -> Unit
) {

    Column(modifier = Modifier.fillMaxSize()) {
        Text("Create the operation here")
        OutlinedTextField(
            value = "0",
            onValueChange = {  },
            label = { Text("Número 1") },
        )
    }
}

@Composable
@Preview(showSystemUi = true)
private fun ScreenOnePreview(){

    CalculatorScreen(
        viewModel = viewModel()
    ){

    }
}