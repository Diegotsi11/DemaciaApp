package com.example.demaciaapp.data

data class Campeon(
    val id: String,
    val nombre: String,
    val titulo: String,
    val rol: String,
    val imagenRes: Int, // Recurso de imagen local
    val historia: String,
    val habilidades: List<Habilidad>,
    val relaciones: List<Relacion>
)

data class Habilidad(
    val nombre: String,
    val descripcion: String,
    val iconoRes: Int? = null // Opcional: recurso de icono
)

data class Relacion(
    val campeonId: String,
    val nombreCampeon: String,
    val descripcion: String,
    val imagenRes: Int
)