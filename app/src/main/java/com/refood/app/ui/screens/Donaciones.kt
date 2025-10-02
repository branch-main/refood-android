package com.refood.app.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.R

// Modelo
data class Donacion(
    val titulo: String,
    val descripcion: String,
    val imagen: Int,
    val ubicacion: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonacionesScreen(donaciones: List<Donacion>) {
    var searchQuery by remember { mutableStateOf("") }
    var showSearch by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (showSearch) {
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Buscar donación...") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                cursorColor = Color(0xFFB21F1F) // 🔹 Cursor rojo como en login
                            )
                        )
                    } else {
                        Text(
                            "Donaciones",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color(0xFFB21F1F) // 🔹 Título en rojo institucional
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { /* Acción perfil */ }) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Perfil",
                            tint = Color(0xFFB21F1F) // 🔹 Ícono perfil en rojo
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showSearch = !showSearch }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar",
                            tint = Color(0xFFB21F1F) // 🔹 Ícono buscar en rojo
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFDFDFD)) // 🔹 Fondo claro minimalista
                .padding(padding)
        ) {
            val filteredList = if (searchQuery.isEmpty()) {
                donaciones
            } else {
                donaciones.filter {
                    it.titulo.contains(searchQuery, ignoreCase = true) ||
                            it.descripcion.contains(searchQuery, ignoreCase = true) ||
                            it.ubicacion.contains(searchQuery, ignoreCase = true)
                }
            }

            filteredList.forEach { donacion ->
                DonacionCard(donacion = donacion)
            }
        }
    }
}

@Composable
fun DonacionCard(donacion: Donacion) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column {
            Image(
                painter = painterResource(id = donacion.imagen),
                contentDescription = donacion.titulo,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = donacion.titulo,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB21F1F), // 🔹 Títulos rojos
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Text(
                text = donacion.descripcion,
                fontSize = 16.sp,
                color = Color(0xFF444444),
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Text(
                text = "📍 ${donacion.ubicacion}",
                fontSize = 14.sp,
                color = Color(0xFF777777),
                modifier = Modifier.padding(12.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {  },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB21F1F)) // 🔹 Reservar en rojo
                ) {
                    Text("Reservar", color = Color.White)
                }

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF444444)) // 🔹 Detalles en gris oscuro
                ) {
                    Text("Detalles", color = Color.White)
                }

                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Donación disponible")
                            putExtra(
                                Intent.EXTRA_TEXT,
                                "🍴 ${donacion.titulo} en ${donacion.ubicacion}\n${donacion.descripcion}"
                            )
                        }
                        context.startActivity(Intent.createChooser(intent, "Compartir vía"))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00897B)) // 🔹 Compartir en verde suave
                ) {
                    Text("Compartir", color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DonacionesPreview() {
    val ejemplo = listOf(
        Donacion("Comida Italiana", "Pasta, ensalada y pan fresco", R.drawable.comidaaa, "Restaurante Roma"),
        Donacion("Comida Japonesa", "Sushi variado y sopa miso", R.drawable.comidaaa, "Sakura Trujillo"),
        Donacion("Comida Criolla", "Arroz con pollo y papa a la huancaína", R.drawable.comidaaa, "El Rincón Peruano")
    )
    DonacionesScreen(donaciones = ejemplo)
}
