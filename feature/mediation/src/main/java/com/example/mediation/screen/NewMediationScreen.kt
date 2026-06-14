package com.example.mediation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.mediation.R
import com.example.mediation.component.TypeSelectItem

private val noiseType = listOf(
    "직접충격 소음 (발걸음, 뛰는 소리, 의자 끄는 소리 등)",
    "공기전달 소음 (TV, 음악, 악기, 대화 소리 등)"
)

private val noiseTime = listOf(
    "주간 (06:00 ~ 22:00)",
    "야간 (22:00 ~ 06:00)"
)

private val noiseFrequency = listOf(
    "한 번 발생",
    "가끔 발생 (주 1~2회)",
    "자주 발생 (주 3회 이상)"
)

@Composable
fun NewMediationScreen(
    onBack: () -> Unit,
    onNextClick: (
        noiseType: String,
        noiseTime: String,
        noiseFrequency: String
    ) -> Unit,
) {
    var selectedNoiseType by remember { mutableStateOf(noiseType[0]) }
    var selectedNoiseTime by remember { mutableStateOf(noiseTime[0]) }
    var selectedNoiseFrequency by remember { mutableStateOf(noiseFrequency[0]) }
    var situationDescription by remember { mutableStateOf("") }

    val isNextEnabled =
        selectedNoiseType.isNotBlank() &&
                selectedNoiseTime.isNotBlank() &&
                selectedNoiseFrequency.isNotBlank() &&
                situationDescription.isNotBlank()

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
                text = "중재 요청",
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
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "소음 유형",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    noiseType.forEach { type ->
                        TypeSelectItem(
                            text = type,
                            selected = selectedNoiseType == type,
                            onClick = {
                                selectedNoiseType = type
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "소음이 주로 발생하는 시간",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    noiseTime.forEach { time ->
                        TypeSelectItem(
                            text = time,
                            selected = selectedNoiseTime == time,
                            onClick = {
                                selectedNoiseTime = time
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "소음의 발생 빈도",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    noiseFrequency.forEach { frequency ->
                        TypeSelectItem(
                            text = frequency,
                            selected = selectedNoiseFrequency == frequency,
                            onClick = {
                                selectedNoiseFrequency = frequency
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "구체적인 상황 설명",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Text(
                    text = "소음이 발생하는 구체적인 상황을 자세히 작성해주세요.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[800]
                )

                BasicTextField(
                    value = situationDescription,
                    onValueChange = { value ->
                        if (value.length <= 500) {
                            situationDescription = value
                        }
                    },
                    textStyle = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(LocalColorTheme.current.gray[100])
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            if (situationDescription.isEmpty()) {
                                Text(
                                    text = "ex. 매일 밤 11시경 윗집에서 뛰는 소리가 나요",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Normal,
                                    color = LocalColorTheme.current.gray[600]
                                )
                            }

                            innerTextField()
                        }
                    }
                )

                Text(
                    text = "${situationDescription.length}/500",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[600],
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isNextEnabled) {
                            LocalColorTheme.current.maincolor[200]
                        } else {
                            LocalColorTheme.current.gray[400]
                        }
                    )
                    .clickable(enabled = isNextEnabled) {
                        onNextClick(
                            selectedNoiseType,
                            selectedNoiseTime,
                            selectedNoiseFrequency
                        )
                    }
                    .padding(vertical = 15.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "다음",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.white
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(10.dp))
                    .background(LocalColorTheme.current.gray[100])
                    .padding(15.dp),
                horizontalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_warning),
                    contentDescription = null,
                    modifier = Modifier.size(15.dp)
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "안내",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black
                    )

                    Text(
                        text = """
 • 작성하신 내용은 AI가 분석하여 중립적인 메시지로 변환됩니다.
 • 원활한 중재를 위해 감정보다는 상황과 사실을 중심으로 작성해 주세요.
 • 생성된 메시지는 전송 전에 자유롭게 수정할 수 있으며, 최종 내용은 반드시 직접 확인해 주세요.
 • 욕설, 비방, 위협성 표현은 일부 완화되거나 제외될 수 있습니다.
 • 민감한 개인정보는 입력하지 않도록 유의해 주세요.
                        """.trimIndent(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.gray[800]
                    )
                }
            }

            Spacer(modifier = Modifier.height(70.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNewMediationScreen() {
    ThemeProvider {
        NewMediationScreen(
            onBack = { },
            onNextClick = { _, _, _ -> }
        )
    }
}