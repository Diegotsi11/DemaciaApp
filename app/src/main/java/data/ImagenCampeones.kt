package com.example.demaciaapp.data

import com.example.demaciaapp.R

object ImagenCampeones {
    fun obtenerImagen(campeonId: String): Int {
        return when (campeonId) {
            "garen" -> R.drawable.garen
            "lux" -> R.drawable.lux
            "jarvan" -> R.drawable.jarvan
            "fiora" -> R.drawable.fiora
            "galio" -> R.drawable.galio
            "kayle" -> R.drawable.kayle
            "lucian" -> R.drawable.lucian
            "morgana" -> R.drawable.morgana
            "poppy" -> R.drawable.poppy
            "quinn" -> R.drawable.quinn
            "senna" -> R.drawable.senna
            "shyvana" -> R.drawable.shyvanna
            "sona" -> R.drawable.sona
            "sylas" -> R.drawable.sylas
            "vayne" -> R.drawable.vayne
            "xinzhao" -> R.drawable.xinzhao
            else -> R.drawable.ic_launcher_foreground
        }
    }
}