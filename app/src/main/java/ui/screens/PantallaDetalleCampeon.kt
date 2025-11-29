package com.example.demaciaapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demaciaapp.data.Campeon
import com.example.demaciaapp.data.Habilidad
import com.example.demaciaapp.data.Relacion
import com.example.demaciaapp.data.ImagenCampeones
import com.example.demaciaapp.data.DatosCampeones

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalleCampeon(
    campeonId: String,
    onNavigateBack: () -> Unit,
    onNavigateToCampeon: (String) -> Unit
) {

    val campeon = remember { obtenerCampeonPorId(campeonId) }

    var tabSeleccionada by remember { mutableStateOf(0) }
    val tabs = listOf("Historia", "Habilidades", "RELACIONES")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        campeon?.nombre ?: "Campeón",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A2332)
                )
            )
        }
    ) { paddingValues ->
        if (campeon != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(paddingValues)
            ) {

                Image(
                    painter = painterResource(id = campeon.imagenRes),
                    contentDescription = campeon.nombre,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )


                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = campeon.nombre,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A2332)
                    )
                    Text(
                        text = campeon.titulo,
                        fontSize = 16.sp,
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(8.dp))


                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFF1A2332),
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = campeon.rol,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }


                TabRow(
                    selectedTabIndex = tabSeleccionada,
                    containerColor = Color.White,
                    contentColor = Color(0xFFD4AF37)
                ) {
                    tabs.forEachIndexed { index, titulo ->
                        Tab(
                            selected = tabSeleccionada == index,
                            onClick = { tabSeleccionada = index },
                            text = {
                                Text(
                                    text = titulo,
                                    fontWeight = if (tabSeleccionada == index) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        )
                    }
                }

                // Contenido según tab seleccionada
                when (tabSeleccionada) {
                    0 -> TabLore(campeon, onNavigateToCampeon)
                    1 -> TabHabilidades(campeon)
                    2 -> TabRelaciones(campeon, onNavigateToCampeon)
                }
            }
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Campeón no encontrado", color = Color.Gray)
            }
        }
    }
}

@Composable
fun TabLore(campeon: Campeon, onNavigateToCampeon: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = campeon.historia.ifEmpty {
                    "Historia del campeón. Aquí irá la biografía completa de ${campeon.nombre}, sus orígenes, motivaciones y papel en Demacia."
                },
                fontSize = 14.sp,
                color = Color.DarkGray,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun TabHabilidades(campeon: Campeon) {
    val habilidadesLista = campeon.habilidades.ifEmpty {
        listOf(
            Habilidad("Habilidad Pasiva", "Descripción de la habilidad pasiva"),
            Habilidad("Habilidad Q", "Descripción de la primera habilidad"),
            Habilidad("Habilidad W", "Descripción de la segunda habilidad"),
            Habilidad("Habilidad E", "Descripción de la tercera habilidad"),
            Habilidad("Habilidad R", "Descripción de la habilidad definitiva")
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(habilidadesLista) { index, habilidad ->
            HabilidadItem(habilidad, index)
        }
    }
}

@Composable
fun HabilidadItem(habilidad: Habilidad, index: Int) {
    val letras = listOf("P", "Q", "W", "E", "R")

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFD4AF37)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = letras.getOrElse(index) { "?" },
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = habilidad.nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1A2332)
                )
                Text(
                    text = habilidad.descripcion,
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun TabRelaciones(campeon: Campeon, onNavigateToCampeon: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(campeon.relaciones.ifEmpty {
            listOf(
                Relacion("lux", "Lux", "Relación de ejemplo con Lux", ImagenCampeones.obtenerImagen("lux")),
                Relacion("jarvan", "Jarvan IV", "Relación de ejemplo con Jarvan IV", ImagenCampeones.obtenerImagen("jarvan"))
            )
        }) { relacion ->
            RelacionItem(relacion, onNavigateToCampeon)
        }
    }
}

@Composable
fun RelacionItem(relacion: Relacion, onNavigateToCampeon: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNavigateToCampeon(relacion.campeonId) },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = relacion.imagenRes),
                contentDescription = relacion.nombreCampeon,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = relacion.nombreCampeon,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF1A2332)
                )
                Text(
                    text = relacion.descripcion,
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    lineHeight = 20.sp
                )
            }
        }
    }
}


fun obtenerCampeonPorId(id: String): Campeon? {
    return DatosCampeones.obtenerTodos().find { it.id == id }
}