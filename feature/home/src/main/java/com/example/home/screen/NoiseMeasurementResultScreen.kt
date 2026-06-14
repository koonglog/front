package com.example.home.screen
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.home.R

@Composable
fun NoiseMeasurementResultScreen(
    noise: Int,
    level: String,
    noiseCaption: String,
    onBack: () -> Unit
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
                text = "소음 측정하기",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Text(
                text = "측정 결과",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.padding(start = 4.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(horizontal = 25.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(30.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(50))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(50)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_measuring),
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = noise.toString(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "dB",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = level,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFFDD8C09)  // 추후 level 값에 따라 다르게 변경 예정
                        )

                        Text(
                            text = noiseCaption,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.gray[800]
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Text(
                text = "층간소음 규제 기준",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.padding(start = 4.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.white)
                    .padding(horizontal = 25.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(15.dp)
                ) {
                    Text(
                        text = "직접 충격 소음",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = LocalColorTheme.current.black
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(10.dp))
                            .background(LocalColorTheme.current.white)
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly,
                        ) {
                            Text(
                                text = "층간 소음 구분",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = LocalColorTheme.current.black,
                                modifier = Modifier.weight(1f)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(25.dp)
                            ) {
                                Text(
                                    text = "주간",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFFDD8C09),
                                    modifier = Modifier.width(40.dp)
                                )

                                Text(
                                    text = "야간",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFF5E73F4),
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(LocalColorTheme.current.gray[200])
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text(
                                text = "1분간 등가소음도 (Leq)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = LocalColorTheme.current.black,
                                modifier = Modifier.weight(1f)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(25.dp)
                            ) {
                                Text(
                                    text = "39dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = LocalColorTheme.current.black,
                                    modifier = Modifier.width(40.dp)
                                )

                                Text(
                                    text = "34dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = LocalColorTheme.current.black,
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text(
                                text = "최고소음도(Lmax)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = LocalColorTheme.current.black,
                                modifier = Modifier.weight(1f)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(25.dp)
                            ) {
                                Text(
                                    text = "57dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFFDE5744),
                                    modifier = Modifier.width(40.dp)
                                )

                                Text(
                                    text = "52dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFFDE5744),
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = "공기전달 소음",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = LocalColorTheme.current.black
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(10.dp))
                            .background(LocalColorTheme.current.white)
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly,
                        ) {
                            Text(
                                text = "층간 소음 구분",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = LocalColorTheme.current.black,
                                modifier = Modifier.weight(1f)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(25.dp)
                            ) {
                                Text(
                                    text = "주간",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFFDD8C09),
                                    modifier = Modifier.width(40.dp)
                                )

                                Text(
                                    text = "야간",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = Color(0xFF5E73F4),
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(LocalColorTheme.current.gray[200])
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text(
                                text = "5분간 등가소음도 (Leq)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = LocalColorTheme.current.black,
                                modifier = Modifier.weight(1f)
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(25.dp)
                            ) {
                                Text(
                                    text = "45dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = LocalColorTheme.current.black,
                                    modifier = Modifier.width(40.dp)
                                )

                                Text(
                                    text = "40dB",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    color = LocalColorTheme.current.black,
                                    modifier = Modifier.width(40.dp)
                                )
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(LocalColorTheme.current.gray[200])
                )
                
                Text(
                    text = """
                        * 주간: 06:00~22:00 / 야간: 22:00~06:00
                        * 규제기준 초과 시 관리사무소 또는 층간소음 이웃사이센터(1661-2642)로 신고 가능
                    """.trimIndent(),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.black
                )
            }
        }

        Spacer(modifier = Modifier.height(70.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNoiseMeasurementResultScreen() {
    ThemeProvider {
        NoiseMeasurementResultScreen(
            noise = 50,
            level = "보통",
            noiseCaption = "일상 대화 수준",
            onBack = { }
        )
    }
}