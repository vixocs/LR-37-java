@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.a32_rpmy

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.a32_rpmy.ui.theme._32RPMYTheme
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _32RPMYTheme {
                val navController = rememberNavController()
                NavGraph(navController, modifier = Modifier)
            }
        }
    }
}

@Composable
fun MainScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {

    val context = LocalContext.current
    val pagerState = rememberPagerState(initialPage = 0) { 3 }
    var selectedTab by remember { mutableIntStateOf(pagerState.currentPage) }
    val namesPages = listOf<String>("Напитки","Блюда","Заведения" )

    LaunchedEffect(selectedTab) {
        pagerState.scrollToPage(selectedTab)
    }

    LaunchedEffect(pagerState.currentPage) {
        selectedTab = pagerState.currentPage
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    modifier = Modifier,
                    title = {Text(text = "Коффе и закуски")},
                    actions = { DotsLoadingAnimation() },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
                TabRow(
                    selectedTabIndex = selectedTab
                ) {
                    for (index in 0 until pagerState.pageCount) {
                        Tab(
                            selected = index == selectedTab,
                            onClick = {
                                selectedTab = index
                            }) {
                            Text(
                                text = namesPages[index],
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    ) {
        paddingValues ->
        Column (
            modifier = Modifier.padding(paddingValues)
        ){
            HorizontalPager(state = pagerState) {
                    currentPage ->
                when(currentPage){
                    0 -> DrinksScreen(navController, sharedViewModel)
                    1 -> DishScreen(navController,sharedViewModel)
                    2 -> EstablishmentScreen(navController,sharedViewModel)
                    else -> {

                    }
                }
            }
        }
    }
}

@Composable
fun DotsLoadingAnimation() {
    val infiniteTransition = rememberInfiniteTransition(label = "dots")

    val animations = List(3) { index ->
        infiniteTransition.animateFloat(
            initialValue = 0.3f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(600, delayMillis = index * 200, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "dot$index"
        )
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        animations.forEach { anim ->
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(Color.Blue.copy(alpha = anim.value), CircleShape)
            )
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview(showBackground = true)
fun MainScreenPreview(){
    MainScreen(navController = rememberNavController(), sharedViewModel = SharedViewModel())
}