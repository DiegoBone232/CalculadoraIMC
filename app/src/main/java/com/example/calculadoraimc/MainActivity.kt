package com.example.calculadoraimc

import android.os.Bundle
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
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraIMCTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "ingreso") {
        composable("ingreso") {
            PantallaIngreso(navController)
        }
        composable(
            route = "resultado/{nombre}/{imc}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("imc") { type = NavType.FloatType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val imc = backStackEntry.arguments?.getFloat("imc") ?: 0f
            PantallaResultado(navController, nombre, imc)
        }
    }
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
                mostrarError = false
                navController?.navigate("resultado/$nombre/$imc")
            } else {
                mostrarError = true
            }
        }) {
            Text("Calcular")
        }
    }
}

@Composable
fun PantallaResultado(navController: NavController, nombre: String, imc: Float) {
    val (categoria, color) = when {
        imc < 18.5f -> "Bajo peso" to Color.Red
        imc < 25.0f -> "Peso normal" to Color.Green
        imc < 30.0f -> "Sobrepeso" to Color(0xFFFFA500)
        else -> "Obesidad" to Color.Red
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Hola $nombre, tu resultado es:",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "%.1f".format(imc),
            style = MaterialTheme.typography.displayMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = categoria,
            color = color,
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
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
