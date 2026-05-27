package com.example.calculadoraimc

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme


class MainActivity : ComponentActivity() {
}


@Composable
fun PantallaIngreso(navController: NavController? = null) {
    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var mostrarError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (mostrarError) {
            Text(
                text = "Por favor, ingresa valores válidos",
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val p = peso.toFloatOrNull()
            val a = altura.toFloatOrNull()

            if (nombre.isNotBlank() && p != null && p > 0 && a != null && a > 0) {
                val imc = p / (a * a)
                Log.d("CalculadoraIMC", "Nombre: $nombre, IMC: $imc")
                mostrarError = false
            } else {
                mostrarError = true
            }
        }) {
            Text("Calcular")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaIngresoPreview() {
    CalculadoraIMCTheme {
        PantallaIngreso()
    }
}
