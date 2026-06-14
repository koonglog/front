package com.example.mediation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.mediation.R
import com.example.mediation.component.MediationStatus
import com.example.mediation.mock.MediationCardMockItem

@Composable
fun MediationDetailScreen(
    item: MediationCardMockItem,
    onBack: () -> Unit,
) {
    val statusText = when (item.status) {
        MediationStatus.WARNING -> "주의 필요"
        MediationStatus.PENDING -> "처리중"
        MediationStatus.COMPLETED -> "완료"
    }

    val statusBackgroundColor = when (item.status) {
        MediationStatus.WARNING -> LocalColorTheme.current.maincolor[300]
        MediationStatus.PENDING -> androidx.compose.ui.graphics.Color(0xFFF1F6FE)
        MediationStatus.COMPLETED -> androidx.compose.ui.graphics.Color(0xFFDCF9E6)
    }

    val statusTextColor = when (item.status) {
        MediationStatus.WARNING -> LocalColorTheme.current.white
        MediationStatus.PENDING -> androidx.compose.ui.graphics.Color(0xFF5E73F4)
        MediationStatus.COMPLETED -> androidx.compose.ui.graphics.Color(0xFF27944C)
    }

    val statusIcon = when (item.status) {
        MediationStatus.WARNING -> R.drawable.ic_white_clock
        MediationStatus.PENDING -> R.drawable.ic_blue_clock
        MediationStatus.COMPLETED -> R.drawable.ic_green_check
    }

    val showQuietTime =
        item.status != MediationStatus.PENDING &&
                item.quietStartTime != null &&
                item.quietEndTime != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalColorTheme.current.white)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 59.dp, start = 23.dp, end = 23.dp)
                .height(24.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_back),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(10.dp)
                    .clickable { onBack() }
            )

            Text(
                text = "중재 결과",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(statusBackgroundColor)
                        .padding(horizontal = 10.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(statusIcon),
                        contentDescription = null,
                        modifier = Modifier.size(11.dp)
                    )

                    Text(
                        text = statusText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = statusTextColor
                    )
                }

                if (item.status != MediationStatus.WARNING) {
                    Text(
                        text = item.noiseType,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light,
                        color = LocalColorTheme.current.gray[800]
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = item.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = item.requestDate,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[800]
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Text(
                    text = "AI 중재 요청 메시지",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Text(
                    text = item.aiMediationMessage,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.black,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(LocalColorTheme.current.gray[100])
                        .padding(horizontal = 15.dp, vertical = 10.dp)
                )
            }

            if (showQuietTime) {
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_gray_clock),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )

                        Text(
                            text = "협의된 조용한 시간",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = item.quietStartTime.orEmpty(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "~",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = item.quietEndTime.orEmpty(),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(70.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMediationDetailScreen_warning() {
    ThemeProvider {
        MediationDetailScreen(
            item = MediationCardMockItem(
                id = 1,
                status = MediationStatus.WARNING,
                noiseType = "직접충격 소음",
                title = "매일 밤 11시경 윗집에서 뛰는 소리",
                requestDate = "2026.04.28",
                completedDate = null,
                aiMediationMessage = """
안녕하세요. 최근 밤 11시경 반복적으로 뛰는 소리와 같은 충격음이 발생하고 있어 생활에 불편을 겪고 있습니다.

해당 시간대에는 발걸음이나 생활 소음을 조금만 주의해주시면 감사하겠습니다.
                """.trimIndent(),
                quietStartTime = "22:00",
                quietEndTime = "06:00"
            ),
            onBack = { },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMediationDetailScreen_pending() {
    ThemeProvider {
        MediationDetailScreen(
            item = MediationCardMockItem(
                id = 9,
                status = MediationStatus.PENDING,
                noiseType = "공기전달 소음",
                title = "새벽 시간대 큰 대화 소리가 반복됨",
                requestDate = "2026.05.01",
                completedDate = null,
                aiMediationMessage = """
안녕하세요. 새벽 시간대에 큰 대화 소리가 반복적으로 들려 수면에 불편을 겪고 있습니다.

늦은 시간에는 대화 소리를 조금 낮춰주시거나 창문을 닫고 생활해주시면 감사하겠습니다.
                """.trimIndent(),
                quietStartTime = null,
                quietEndTime = null
            ),
            onBack = { },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMediationDetailScreen_completed() {
    ThemeProvider {
        MediationDetailScreen(
            item = MediationCardMockItem(
                id = 10,
                status = MediationStatus.COMPLETED,
                noiseType = "직접충격 소음",
                title = "주말마다 발망치 소리가 지속적으로 발생",
                requestDate = "2026.05.04",
                completedDate = "2026.05.05",
                aiMediationMessage = """
안녕하세요. 주말마다 발걸음으로 인한 충격음이 지속적으로 발생하고 있습니다.

휴식 시간대에는 발걸음 소리가 크게 전달될 수 있어 조금만 주의 부탁드립니다.
                """.trimIndent(),
                quietStartTime = "22:00",
                quietEndTime = "07:00"
            ),
            onBack = { },
        )
    }
}