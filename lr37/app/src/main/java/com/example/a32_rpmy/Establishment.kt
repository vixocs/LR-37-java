@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.a32_rpmy

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter

// ---------- СПИСОК ЗАВЕДЕНИЙ ----------
@Composable
fun EstablishmentScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(establishmentsList) { establishment ->
                EstablishmentItem(
                    establishment = establishment,
                    onClick = {
                        sharedViewModel.setEstablishment(establishment)
                        navController.navigate(SealedScreens.EstablishmentDetails.route)
                    }
                )
            }
        }
    }
}

@Composable
fun EstablishmentItem(
    establishment: Establishment,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.9f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(establishment.imageUrl),
                contentDescription = establishment.name,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // Градиентный фон
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                Color.Transparent,
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                            ),
                            startY = 0.6f,
                            endY = 380f
                        )
                    )
            )

            // Текст
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = establishment.name,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = establishment.address,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = establishment.timeWork,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun EstablishmentDetailsScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val establishment = sharedViewModel.selectedEstablishment
    val isDark = isSystemInDarkTheme()
    val background = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface

    if (establishment == null) return

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(establishment.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        },
        bottomBar = {
            Surface(tonalElevation = 8.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { /* TODO: Позвонить */ },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Позвонить")
                    }

                    Button(
                        onClick = { /* TODO: Забронировать */ },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Забронировать")
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(paddingValues)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(surface)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(establishment.imageUrl),
                    contentDescription = establishment.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                if (isDark) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xAA121212))
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = establishment.name,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Адрес",
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = establishment.address,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Icon(
                    Icons.Default.Create,
                    contentDescription = "Время работы",
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = establishment.timeWork,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = establishment.description,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 16.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}


val establishmentsList = listOf(
    Establishment(
        id = 1,
        name = "Кофейня Central Perk",
        description = "Уютная кофейня с ароматным кофе и десертами. Отличное место для встреч и отдыха.",
        imageUrl = "https://images.unsplash.com/photo-1554118811-1e0d58224f24?w=600",
        address = "ул. Пушкина, 10",
        timeWork = "08:00 - 22:00"
    ),
    Establishment(
        id = 2,
        name = "Ресторан Италия",
        description = "Аутентичная итальянская кухня, свежая паста и пицца из дровяной печи.",
        imageUrl = "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=600",
        address = "пр. Ленина, 25",
        timeWork = "11:00 - 23:00"
    ),
    Establishment(
        id = 3,
        name = "Бар Sky Lounge",
        description = "Панорамный бар на крыше с живой музыкой и авторскими коктейлями.",
        imageUrl = "https://images.unsplash.com/photo-1572116469696-31de0f17cc34?w=600",
        address = "ул. Садовая, 15",
        timeWork = "18:00 - 02:00"
    )
)
