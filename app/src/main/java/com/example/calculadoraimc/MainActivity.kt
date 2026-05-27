package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme


class MainActivity : ComponentActivity() {
}


@Composable
fun PantallaIngreso(navController: NavController? = null) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = "",
            onValueChange = {},
            label = { Text("Nombre") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = "",
            onValueChange = {},
            label = { Text("Peso (kg)") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = "",
            onValueChange = {},
            label = { Text("Altura (m)") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { }) {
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
