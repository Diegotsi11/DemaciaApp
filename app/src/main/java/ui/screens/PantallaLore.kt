package com.example.demaciaapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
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
import com.example.demaciaapp.R
import com.example.demaciaapp.data.Campeon
import com.example.demaciaapp.data.DatosCampeones

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLore(onNavigateToCampeon: (String) -> Unit) {

    val todosLosCampeones = remember { obtenerCampeones() }


    var textoBusqueda by remember { mutableStateOf("") }


    val campeonesFilterados = remember(textoBusqueda, todosLosCampeones) {
        if (textoBusqueda.isBlank()) {
            todosLosCampeones
        } else {
            todosLosCampeones.filter { campeon ->
                campeon.nombre.contains(textoBusqueda, ignoreCase = true) ||
                        campeon.titulo.contains(textoBusqueda, ignoreCase = true)
            }
        }
    }

    var expandedFoundation by remember { mutableStateOf(false) }
    var expandedValues by remember { mutableStateOf(false) }
    var expandedMonarchy by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Historia de Demacia",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A2332)
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            item {
                Image(
                    painter = painterResource(id = R.drawable.castillo),
                    contentDescription = "Castillo de Demacia",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(16.dp))
            }


            item {
                Text(
                    text = "El Corazón de Demacia",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A2332)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }


            item {
                Text(
                    text = "En las tierras de Runaterra, Demacia brilla como una fortaleza de piedra blanca. Sus muros protegen a quienes creen en la justicia, y sus guerreros luchan por un ideal: un mundo donde la luz triunfe sobre las sombras.",
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
            }


            item {
                SeccionExpandible(
                    titulo = "La Fundación de Demacia",
                    expandido = expandedFoundation,
                    onExpandir = { expandedFoundation = !expandedFoundation },
                    contenido = "La historia de su fundación después de las Guerras Rúnicas, un refugio para aquellos que buscaban paz y estabilidad en un mundo caótico. Construida de petricita, la piedra blanca que amortigua la magia, Demacia se levantó como un bastión contra la hechicería."
                )
                Spacer(modifier = Modifier.height(8.dp))
            }


            item {
                SeccionExpandible(
                    titulo = "Los Valores de Demacia",
                    expandido = expandedValues,
                    onExpandir = { expandedValues = !expandedValues },
                    contenido = "Honor, justicia y deber por encima de todo. Los demacianos valoran la fuerza, la lealtad y la protección de los débiles."
                )
                Spacer(modifier = Modifier.height(8.dp))
            }


            item {
                SeccionExpandible(
                    titulo = "La Monarquía y la Nobleza",
                    expandido = expandedMonarchy,
                    onExpandir = { expandedMonarchy = !expandedMonarchy },
                    contenido = "Liderada por la dinastía Escudo de Luz, con el Rey Jarvan III y el Príncipe Jarvan IV al mando."
                )
                Spacer(modifier = Modifier.height(24.dp))
            }


            item {
                Text(
                    text = "Campeones Notables",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A2332)
                )
                Spacer(modifier = Modifier.height(12.dp))
            }


            item {
                OutlinedTextField(
                    value = textoBusqueda,
                    onValueChange = { textoBusqueda = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    placeholder = {
                        Text(
                            text = "Buscar campeón...",
                            color = Color.Gray
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar",
                            tint = Color(0xFFD4AF37)
                        )
                    },
                    trailingIcon = {
                        if (textoBusqueda.isNotEmpty()) {
                            IconButton(onClick = { textoBusqueda = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Limpiar",
                                    tint = Color.Gray
                                )
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFD4AF37),
                        unfocusedBorderColor = Color(0xFF1A2332),
                        focusedTextColor = Color(0xFF1A2332),
                        unfocusedTextColor = Color(0xFF1A2332),
                        cursorColor = Color(0xFFD4AF37)
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }


            if (campeonesFilterados.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No se encontraron campeones",
                            fontSize = 16.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            } else {
                // Grid de campeones filtrados
                item {
                    val gridHeight = ((campeonesFilterados.size + 2) / 3) * 120
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        modifier = Modifier.height(gridHeight.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(campeonesFilterados) { campeon ->
                            CampeonItem(
                                campeon = campeon,
                                onClick = { onNavigateToCampeon(campeon.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SeccionExpandible(
    titulo: String,
    expandido: Boolean,
    onExpandir: () -> Unit,
    contenido: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onExpandir() },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A2332)
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = titulo,
                    color = Color(0xFFD4AF37),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Icon(
                    imageVector = if (expandido) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color(0xFFD4AF37)
                )
            }

            if (expandido) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = contenido,
                    color = Color.White,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun CampeonItem(campeon: Campeon, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {

        Image(
            painter = painterResource(id = campeon.imagenRes),
            contentDescription = campeon.nombre,
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = campeon.nombre,
            fontSize = 12.sp,
            color = Color(0xFF1A2332),
            fontWeight = FontWeight.Medium
        )
    }
}


fun obtenerCampeones(): List<Campeon> {
    return DatosCampeones.obtenerTodos()
}