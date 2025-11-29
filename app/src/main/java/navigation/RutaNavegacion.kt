package com.example.demaciaapp.navigation

sealed class RutaNavegacion(val ruta: String) {
    object PantallaSplash : RutaNavegacion("splash")
    object PantallaLore : RutaNavegacion("lore")
    object DetalleCampeon : RutaNavegacion("campeon/{campeonId}") {
        fun crearRuta(campeonId: String) = "campeon/$campeonId"
    }
}