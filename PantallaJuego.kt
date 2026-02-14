package com.example.a2048

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GameScreen() {
    var tablero by remember { mutableStateOf(List(16) { 0 }) }
    var nombreUser by remember { mutableStateOf("") }
    var juegoTerminado by remember { mutableStateOf(false) }

    val score = tablero.sum()
    val best = tablero.maxOrNull() ?: 0

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Puntajes(score, best)

        Spacer(modifier = Modifier.height(20.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            for (i in 0 until 4) {
                FilaBotones(indiceInicial = i * 4,
                    tablero = tablero,
                    alHacerClick = { indice ->
                        tablero = ActTablero(tablero, indice)

                        if (tablero[indice] > 2048) {
                            juegoTerminado = true
                        }
                    }
                )
            }
        }

        FilaNavegacion()

        Button(
            onClick = { tablero = List(16) { 0 }
                juegoTerminado = false
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8F7A66)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Jugar de nuevo")
        }

        OutlinedTextField(value = nombreUser,
            onValueChange = { nombreUser = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
    }

    if (juegoTerminado) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Game Over") },
            text = {
                val mensaje = if (nombreUser.isNotEmpty()) "$nombreUser sigue participando" else "Sigue participando"
                Text(mensaje)
            },
            confirmButton = {
                Button(onClick = { tablero = List(16) { 0 }
                    juegoTerminado = false
                }) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun Puntajes(score: Int, best: Int) {
    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TextoPuntaje("Score", score.toString())
        TextoPuntaje("Best", best.toString())
    }
}

@Composable
fun TextoPuntaje(titulo: String, valor: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFBBADA0))) {
        Column(modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(titulo, color = Color.White, fontWeight = FontWeight.Bold)
            Text(valor, color = Color.White, fontSize = 20.sp)
        }
    }
}

@Composable
fun FilaBotones(indiceInicial: Int, tablero: List<Int>, alHacerClick: (Int) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(4) { i ->
            val indexReal = indiceInicial + i
            val numero = tablero[indexReal]

            Button(
                onClick = { alHacerClick(indexReal) },
                modifier = Modifier.size(75.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = obtenerColor(numero)
                ),
                shape = MaterialTheme.shapes.small
            ) {
                if (numero > 0) {
                    Text(
                        text = numero.toString(),
                        color = if (numero > 4) Color.White else Color(0xFF776E65),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun FilaNavegacion() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        IconButton(onClick = {}) {
            Icon(Icons.Default.ArrowBack,
                contentDescription = "Regresar",
                tint = Color(0xFF776E65),
                modifier = Modifier.size(40.dp)
            )
        }
        Spacer(modifier = Modifier.width(40.dp))
        IconButton(onClick = { }) {
            Icon(Icons.Default.Refresh,
                contentDescription = "Cambiar",
                tint = Color(0xFF776E65),
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    GameScreen()
}