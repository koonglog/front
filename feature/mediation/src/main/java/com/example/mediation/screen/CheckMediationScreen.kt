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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.mediation.R

@Composable
fun CheckMediationScreen(
    aiMediationMessage: String,
    noiseType: String,
    noiseTime: String,
    noiseFrequency: String,
    onBack: () -> Unit,
    onNextClick: () -> Unit
) {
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
                    text = "AI 중재 요청 메시지",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = LocalColorTheme.current.black
                )

                Text(
                    text = "AI가 생성한 메시지를 자유롭게 수정할 수 있습니다. 감정적인 표현 보다는 사실에 기반한 중립적인 표현을 권장합니다.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[800]
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(LocalColorTheme.current.gray[100])
                        .padding(horizontal = 15.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = aiMediationMessage,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    )
                }

                Text(
                    text = "${aiMediationMessage.length}/500",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[600],
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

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
                    text = "요청 정보"
                )

                Row {
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = "소음 유형",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "발생 시간",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "발생 빈도",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = noiseType,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = noiseTime,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = noiseFrequency,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(LocalColorTheme.current.maincolor[100])
                        .clickable { onBack() }
                        .padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "다시 작성",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.white
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(LocalColorTheme.current.maincolor[300])
                        .clickable { onNextClick() }
                        .padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "확인 및 전송하기",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.white
                    )
                }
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
fun PreviewCheckMediationScreen() {
    ThemeProvider {
        CheckMediationScreen(
            aiMediationMessage = """
안녕하세요. 최근 위층에서 발생하는 것으로 추정되는 층간소음으로 인해 생활에 불편을 겪고 있어 문의드립니다.

소음은 주로 바닥을 세게 걷거나 뛰는 듯한 직접충격 소음 형태로 들리며, 일부 시간대에는 가구를 끄는 소리나 쿵 하는 소리가 반복적으로 발생하고 있습니다.
해당 소음은 주로 야간 시간대에 자주 발생하는 편이며, 최근 들어 빈도도 잦아진 상황입니다.

입주민 간 원만한 생활을 위해 관련 세대에 주의 및 협조 안내를 부탁드립니다.
            """.trimIndent(),
            noiseType = "직접충격 소음",
            noiseTime = "야간 (22:00 ~ 06:00)",
            noiseFrequency = "자주 발생 (주 3회 이상)",
            onBack = { },
            onNextClick = { }
        )
    }
}