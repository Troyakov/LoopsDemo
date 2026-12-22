package com.example.loopsdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loopsdemo.ui.theme.LoopsDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoopsDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DemoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DemoScreen(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Введите n (1..20)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = result,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val n = input.trim().toIntOrNull()

            if (n == null || n < 1) {
                result = "Ошибка: введите натуральное число (n >= 1)"
                return@Button
            }

            if (n > 20) {
                result = "n слишком большое (максимум 20 для типа Long)"
                return@Button
            }

            // Цикл for: вычисляем n!
            var fact = 1L
            for (i in 2..n) {
                fact *= i
            }

            // Цикл while: ищем k, такое что k*(k+1)*(k+2) >= n!
            var k = 1L
            var product = k * (k + 1) * (k + 2)
            while (product < fact) {
                k++
                product = k * (k + 1) * (k + 2)
            }

            result = if (product == fact) {
                "n! = $fact\nМожно представить:\n$k * ${k + 1} * ${k + 2} = $fact"
            } else {
                "n! = $fact\nНельзя представить в виде произведения трёх последовательных чисел"
            }
        }) {
            Text("OK")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DemoScreenPreview() {
    LoopsDemoTheme {
        DemoScreen()
    }
}