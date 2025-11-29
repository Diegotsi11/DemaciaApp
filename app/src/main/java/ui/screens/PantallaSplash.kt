package com.example.demaciaapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demaciaapp.R
import androidx.compose.ui.draw.blur

@Composable
fun PantallaSplash(onNavigateToLore: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.demacia_splash),
            contentDescription = "Fondo Demacia",
            modifier = Modifier
                .fillMaxSize()
                .blur(2.dp), // Difumina ligeramente para que resalten los textos
            contentScale = ContentScale.Crop
        )

        // Capa oscura semi-transparente para mejorar legibilidad
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xAA000000)) // Negro con transparencia
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
                .size(80.dp)
        ) {
            AdornoEsquina(rotacion = 0f)
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .size(80.dp)
        ) {
            AdornoEsquina(rotacion = 90f)
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .size(80.dp)
        ) {
            AdornoEsquina(rotacion = 270f)
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(80.dp)
        ) {
            AdornoEsquina(rotacion = 180f)
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp)
        ) {

            Spacer(modifier = Modifier.height(100.dp))

            // Mensaje principal - DORADO LOL
            Text(
                text = "DEMACIA",
                fontSize = 56.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFC89B3C), // DORADO OFICIAL LOL
                textAlign = TextAlign.Center,
                letterSpacing = 4.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Subtítulo
            Text(
                text = "Justicia y Honor",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Descubre la épica historia del reino",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFFE0E0E0), // Blanco grisáceo
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1f))

            // Botón Descubrir - AZUL CON LETRAS BLANCAS
            Button(
                onClick = onNavigateToLore,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF005A82) // AZUL DEMACIA
                ),
                modifier = Modifier
                    .width(250.dp)
                    .height(56.dp)
            ) {
                Text(
                    text = "DESCUBRIR",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White, // BLANCO
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}

@Composable
fun AdornoEsquina(rotacion: Float) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .rotate(rotacion)
    ) {

        Column {

            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(3.dp)
                    .background(
                        color = Color(0xFFFFD700), // Dorado brillante
                        shape = RoundedCornerShape(2.dp)
                    )
            )

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(2.dp)
                    .background(
                        color = Color(0xFFFFFFFF), // Blanco
                        shape = RoundedCornerShape(1.dp)
                    )
            )
        }

        Row {
            Column {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height(60.dp)
                        .background(
                            color = Color(0xFFFFD700), // Dorado brillante
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }

            Spacer(modifier = Modifier.width(2.dp))

            Column {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(
                            color = Color(0xFFFFFFFF), // Blanco
                            shape = RoundedCornerShape(1.dp)
                        )
                )
            }
        }

        Box(
            modifier = Modifier
                .size(8.dp)
                .background(
                    color = Color(0xFFFFD700),
                    shape = RoundedCornerShape(4.dp)
                )
        )
    }
}