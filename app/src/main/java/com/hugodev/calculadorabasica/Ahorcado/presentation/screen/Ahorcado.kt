package com.hugodev.calculadorabasica.Ahorcado.presentation.screen

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hugodev.calculadorabasica.Ahorcado.presentation.viewModel.AhorcadoViewModel

@Composable
fun Ahorcado(viewModel: AhorcadoViewModel) {
    val palabraVisual by viewModel.palabraOculta.observeAsState("")
    val vidas by viewModel.intentos.observeAsState(6)
    val usadas by viewModel.letrasUsadas.observeAsState(emptySet())

    val abecedario = ('A'..'Z').toList()

    Column(
        modifier = Modifier
            .padding(3.dp)
            .background(Color.Gray)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Text(text = "AHORCADO", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Vidas restantes: $vidas",
            fontSize = 20.sp,
            color = if (vidas <= 2) Color.Red else Color.Black
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(text = palabraVisual, fontSize = 35.sp, style = MaterialTheme.typography.displayMedium)

        Spacer(modifier = Modifier.weight(1f))

        if (viewModel.gano()) {
            Text("¡GANASTE!", color = Color(0xFF2E7D32), fontSize = 30.sp)
            Button(onClick = { viewModel.reiniciarJuego() }) { Text("Jugar de nuevo") }
        } else if (viewModel.perdio()) {
            Text("PERDISTE GG", color = Color.Red, fontSize = 30.sp)
            Button(onClick = { viewModel.reiniciarJuego() }) { Text("Reintentar") }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.height(400.dp)
                    .background(Color.DarkGray)
                    .align(Alignment.CenterHorizontally)

            ) {
                items(abecedario) { letra ->
                    val yaPresionada = usadas.contains(letra)
                    Button(
                        onClick = { viewModel.presionarLetra(letra) },
                        enabled = !yaPresionada,

                    ) {
                        Text(text = letra.toString())
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAhorcado() {
    Ahorcado(viewModel = AhorcadoViewModel())
}