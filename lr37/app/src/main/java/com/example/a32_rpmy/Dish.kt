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

@Composable
fun DishScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(dishList){ dish ->
                DishItem(
                    navController,
                    dish,
                    sharedViewModel
                )
            }
        }
    }
}

@Composable
fun DishItem(
    navController: NavController,
    dish: Dish,
    sharedViewModel: SharedViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .aspectRatio(0.8f)
            .clickable {
                sharedViewModel.setDish(dish)
                navController.navigate(SealedScreens.DishDescription.route)
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Фон — изображение пиццы
            Image(
                painter = rememberAsyncImagePainter(model = dish.imageUrl),
                contentDescription = dish.name,
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // Градиент
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Transparent,
                                Color.Transparent,
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                                MaterialTheme.colorScheme.surface
                            ),
                            startY = 0.6f,
                            endY = 380f
                        )
                    )
            )

            // Текст внизу карточки
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = dish.name,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = dish.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${dish.price} руб.",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun DishDetails(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val dish = sharedViewModel.selectedDish
    val isDark = isSystemInDarkTheme()
    val cardBackground = if (isDark) Color(0xFF121212) else MaterialTheme.colorScheme.surface
    val backgroundColor = MaterialTheme.colorScheme.background

    if (dish == null) {
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Контейнер для картинки с адаптивной маской
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(cardBackground)
        ) {
            Image(
                painter = rememberAsyncImagePainter(dish.imageUrl),
                contentDescription = dish.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Адаптивная тёмная маска для темной темы
            if (isDark) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xAA121212))
                )
            }
        }

        Text(
            text = dish.name,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = dish.description,
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Цена: ${dish.price} руб.",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.popBackStack()
                sharedViewModel.clearDish()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Назад в меню")
        }
    }
}


val dishList = listOf(
    Dish(
        id = 1,
        name = "Мега грибная",
        description = "30 см, традиционное тесто, 600 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/01997a84fcea705bb28a454aee30a44e.jpg",
        price = 24.90
    ),

    Dish(
        id = 2,
        name = "Двойная пепперони",
        description = "30 см, традиционное тесто, 610 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/11ee7d5ec202addc89dbf11e483fa8c0.jpg",
        price = 26.90
    ),
    Dish(
        id = 3,
        name = "Додо",
        description = "30 см, традиционное тесто, 580 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/0198608a4c4277b09176e1a70bde1398.jpg",
        price = 22.90
    ),
    Dish(
        id = 4,
        name = "Чоризо Фреш",
        description = "30 см, традиционное тесто, 570 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/11ee7d5f0724840f8f7d7a05cfc4c2ec.jpg",
        price = 23.90
    ),
    Dish(
        id = 5,
        name = "Карбонара",
        description = "30 см, традиционное тесто, 590 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/0195adb93a2c7585b705a2b4b23c860d.jpg",
        price = 25.90
    ),
    Dish(
        id = 6,
        name = "Цыпленок барбекю",
        description = "30 см, традиционное тесто, 610 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/11ee7d5ec9615e31ad4c9509ba59e663.jpg",
        price = 26.90
    ),
    Dish(
        id = 7,
        name = "Ветчина и сыр",
        description = "30 см, традиционное тесто, 540 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/11ee7d5ee6205dbdaaf82f94a1b8766f.jpg",
        price = 21.90
    ),
    Dish(
        id = 8,
        name = "Кантри-пицца",
        description = "30 см, традиционное тесто, 680 г",
        imageUrl = "https://media.dodostatic.net/image/r:292x292/0195adb2c64b72caa1c188b4292233cd.jpg",
        price = 21.90
    ),
)