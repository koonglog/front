package com.example.mediation

import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mediation.mock.MediationDummyData
import com.example.mediation.screen.CheckMediationScreen
import com.example.mediation.screen.MediationDetailScreen
import com.example.mediation.screen.MediationScreen
import com.example.mediation.screen.NewMediationScreen
import com.example.mediation.screen.ReceiveMediationScreen
import com.example.mediation.screen.SendMediationScreen

@Composable
fun MediationApp(viewModel: MediationViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = "mediation"
    ) {
        composable("mediation") {
            MediationScreen(
                pendingMediation = 1,
                completedMediation = 2,
                onNewMediationClick = {
                    navController.navigate("mediation_new")
                },
                onReceiveMoreClick = {
                    navController.navigate("mediation_receive_list")
                },
                onSendMoreClick = {
                    navController.navigate("mediation_send_list")
                }
            )
        }

        composable("mediation_new") {
            NewMediationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNextClick =  { noiseType, noiseTime, noiseFrequency ->
                    navController.navigate(
                        "check_mediation/" +
                                "${Uri.encode(noiseType)}/" +
                                "${Uri.encode(noiseTime)}/" +
                                Uri.encode(noiseFrequency)
                    )
                }
            )
        }

        composable(
            route = "check_mediation/{noiseType}/{noiseTime}/{noiseFrequency}",
            arguments = listOf(
                navArgument("noiseType") {
                    type = NavType.StringType
                },
                navArgument("noiseTime") {
                    type = NavType.StringType
                },
                navArgument("noiseFrequency") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val noiseType = backStackEntry.arguments?.getString("noiseType").orEmpty()
            val noiseTime = backStackEntry.arguments?.getString("noiseTime").orEmpty()
            val noiseFrequency = backStackEntry.arguments?.getString("noiseFrequency").orEmpty()

            CheckMediationScreen(
                aiMediationMessage = """
안녕하세요. 최근 층간소음으로 인해 생활에 불편을 겪고 있어 문의드립니다.

소음 유형은 $noiseType 형태로 확인되며, 주로 $noiseTime 시간대에 발생하고 있습니다.
발생 빈도는 $noiseFrequency 수준으로 반복되고 있어 관련 세대에 주의 및 협조 안내를 부탁드립니다.

입주민 간 원만한 생활을 위해 중립적인 안내를 요청드립니다.
                """.trimIndent(),
                noiseType = noiseType,
                noiseTime = noiseTime,
                noiseFrequency = noiseFrequency,
                onBack = {
                    navController.popBackStack()
                },
                onNextClick = {
                    Toast.makeText(
                        context,
                        "전송이 완료되었습니다.",
                        Toast.LENGTH_SHORT
                    ).show()

                    navController.navigate("mediation") {
                        popUpTo("mediation") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("mediation_receive_list") {
            ReceiveMediationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onItemClick = { mediationId ->
                    navController.navigate("mediation_detail/$mediationId")
                }
            )
        }

        composable("mediation_send_list") {
            SendMediationScreen(
                onBack = {
                    navController.popBackStack()
                },
                onItemClick = { mediationId ->
                    navController.navigate("mediation_detail/$mediationId")
                }
            )
        }

        composable(
            route = "mediation_detail/{mediationId}",
            arguments = listOf(
                navArgument("mediationId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val mediationId = backStackEntry.arguments?.getInt("mediationId") ?: -1

            val mediationItem =
                (MediationDummyData.receivedMediationItems + MediationDummyData.sentMediationItems)
                    .find { it.id == mediationId }

            mediationItem?.let { item ->
                MediationDetailScreen(
                    item = item,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}