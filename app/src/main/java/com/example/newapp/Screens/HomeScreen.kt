package com.example.newapp.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow


data class LastNewsItem(
    val title: String,
    val date: String
)

@Composable
fun HomeScreen() {
    var searchText by remember { mutableStateOf(TextFieldValue("")) }
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("Noticias", "Eventos", "Clima")


    val lastNews = listOf(
        LastNewsItem(
            "El presidente de EE.UU. no muestra signos de arrepentimiento...",
            "febrero 08 – 2024"
        ),
        LastNewsItem(
            "Bañarse en la piscina del desierto de Cleopatra",
            "febrero 10 – 2024"
        ),
        LastNewsItem(
            "La NASA confirma hallazgos de agua congelada en Marte",
            "febrero 12 – 2024"
        ),
        LastNewsItem(
            "La inteligencia artificial revoluciona el mundo laboral",
            "febrero 15 – 2024"
        ),
        LastNewsItem(
            "Miles marchan en apoyo a la paz en Europa",
            "febrero 18 – 2024"
        )
    )

    val worldNews = listOf("Mundo 1", "Mundo 2", "Mundo 3", "Mundo 4")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = { Text("Buscar") },
            leadingIcon = {
                Icon(Icons.Default.Home, contentDescription = "Buscar")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))


        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { if (index == 0) selectedTab = index },
                    enabled = index == 0,
                    text = {
                        Text(
                            text = title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color.Black,
                            textAlign = TextAlign.Center
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text(
            text = "Últimas noticias",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(lastNews) { news ->
                Card(
                    modifier = Modifier
                        .size(220.dp, 140.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF6C63FF)),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = news.title,
                            color = Color.White,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = news.date,
                            color = Color.White,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text(
            text = "Alrededor del mundo",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(worldNews) { _ -> // cuadros vacíos
                Box(
                    modifier = Modifier
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.LightGray)
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen()
    }
}
