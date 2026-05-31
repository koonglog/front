package com.example.log

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.log.screen.LogListScreen
import com.example.log.screen.LogScreen

@Composable
fun LogApp (
    viewModel: LogViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "log"
    ) {
        composable("log") {
            LogScreen(
                todayNoiseCount = 5,
                todayNoiseCoundCap = "평소보다 12% 감소",
                recentAvg = 42,
                recentAvgCap = "주의단계 (오후 10시 이후)",
                recentPattern = "야간 반복 소음 주의",
                recentPatternCap = "최근 7일간 인근 세대에서 소음이 반복적으로 감지되었어요",
                onMoreClick = {
                    navController.navigate("log_list")
                }
            )
        }

        composable("log_list") {
            LogListScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}