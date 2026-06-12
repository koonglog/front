package com.example.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.home.mock.NoticeDummyData
import com.example.home.screen.HomeScreen
import com.example.home.screen.NoiseMeasurementResultScreen
import com.example.home.screen.NoiseMeasurementScreen
import com.example.home.screen.NoticeDetailScreen
import com.example.home.screen.NoticeListScreen
import kotlinx.coroutines.delay

@Composable
fun HomeApp (
    viewModel: HomeViewModel
) {
    val navController = rememberNavController()
    val noticeItems = NoticeDummyData.noticeItems

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                noticeItems = noticeItems,
                onNoticeMoreClick = {
                    navController.navigate("notice_list")
                },
                onNoticeClick = { noticeId ->
                    navController.navigate("notice_detail/$noticeId")
                },
                onNoiseMeasurementClick = {
                    navController.navigate("noise_measurement")
                }
            )
        }

        composable("notice_list") {
            NoticeListScreen(
                noticeItems = noticeItems,
                onBack = {
                    navController.popBackStack()
                },
                onNoticeClick = { noticeId ->
                    navController.navigate("notice_detail/$noticeId")
                }
            )
        }

        composable(
            route = "notice_detail/{noticeId}",
            arguments = listOf(
                navArgument("noticeId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val noticeId = backStackEntry.arguments?.getInt("noticeId")

            val notice = noticeItems.find { it.id == noticeId }

            if (notice == null) {
                navController.popBackStack()
            } else {
                NoticeDetailScreen(
                    notice = notice,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }

        composable("noise_measurement") {
            LaunchedEffect(Unit) {
                delay(10000)

                navController.navigate("noise_measurement_result") {
                    popUpTo("noise_measurement") {
                        inclusive = true
                    }
                }
            }

            NoiseMeasurementScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("noise_measurement_result") {
            NoiseMeasurementResultScreen(
                noise = 50,
                level = "보통",
                noiseCaption = "일상 대화 수준",
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}