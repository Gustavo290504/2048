package com.example.a2048

import androidx.compose.ui.graphics.Color

fun obtenerColor(numero: Int): Color {
    return when (numero) {
        0 -> Color(0xFFCDC1B4) // Gris (vacío)
        2 -> Color(0xFFEEE4DA)
        4 -> Color(0xFFEDE0C8)
        8 -> Color(0xFFF2B179)
        16 -> Color(0xFFF59563)
        32 -> Color(0xFFF67C5F)
        64 -> Color(0xFFF65E3B)
        128 -> Color(0xFFEDCF72)
        256 -> Color(0xFFEDCC61)
        512 -> Color(0xFFEDC850)
        1024 -> Color(0xFFEDC53F)
        2048 -> Color(0xFFEDC22E)
        else -> Color.Black
    }
}

fun ActTablero(tableroActual:List<Int>, indice:Int):List<Int>{
    val listaNueva = tableroActual.toMutableList()
    val valorActual = listaNueva[indice]

    if (valorActual == 0){
        listaNueva[indice] = 2
    }else{
        listaNueva[indice] = valorActual * 2
    }
    return listaNueva
}
