package com.example.log.screen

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.model.NoiseEventLogItem
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.design.tob.bar.TopBar
import com.example.log.R
import com.example.log.component.NoiseEventLogCardItem
import com.example.log.mock.NoiseEventLogDummyData

@Composable
fun LogScreen(
    todayNoiseCount: Int,
    todayNoiseCoundCap: String,
    recentAvg: Int,
    recentAvgCap: String,
    recentPattern: String,
    recentPatternCap: String,
    noiseEventLogs: List<NoiseEventLogItem> = NoiseEventLogDummyData.noiseEventLogItems,
    onMoreClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalColorTheme.current.white)
            .verticalScroll(rememberScrollState())
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 47.dp)
        ) {
            TopBar()
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, bottom = 150.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .padding(start = 10.dp)
                ) {
                    Text(
                        text = "실시간 현황",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LocalColorTheme.current.black
                    )

                    Text(
                        text = "우리 집 층간소음 발생 데이터",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.gray[800]
                    )
                }

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(7.dp))
                        .background(LocalColorTheme.current.maincolor[100])
                        .padding(horizontal = 10.dp, vertical = 7.dp)
                        .clickable {  },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_reload),
                        contentDescription = null,
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "새로고침하기",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "오늘의 충력 소음 횟수",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.black
                        )

                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(Color(0xFFF1F6FE))
                                .padding(4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_blue_log),
                                contentDescription = null,
                                modifier = Modifier.width(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = todayNoiseCount.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "회",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFDCF9E6))
                            .padding(horizontal = 10.dp)
                    ) {
                        Text(
                            text = todayNoiseCoundCap,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFF27944C)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "최근 평균 강도",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.black
                        )

                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(Color(0xFFFAF3CC))
                                .padding(4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_orange_caution),
                                contentDescription = null,
                                modifier = Modifier.width(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = recentAvg.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "dB",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.black
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFFAF3CC))
                            .padding(horizontal = 10.dp)
                    ) {
                        Text(
                            text = recentAvgCap,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFFDD8C09)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "최근 소음 패턴",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.black
                        )

                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(Color(0xFFF1F6FE))
                                .padding(4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_blue_chart),
                                contentDescription = null,
                                modifier = Modifier.width(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))


                    Text(
                        text = recentPattern,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFF1F6FE))
                            .padding(horizontal = 10.dp)
                    ) {
                        Text(
                            text = recentPatternCap,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFF5E73F4)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "최근 이벤트 로그",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.black
                        )

                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(5.dp))
                                .background(Color(0xFFFAF3CC))
                                .padding(horizontal = 7.dp)
                                .clickable { onMoreClick() },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "더보기",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color(0xFFDD8C09)
                            )

                            Image(
                                painter = painterResource(R.drawable.ic_orange_go),
                                contentDescription = null,
                                modifier = Modifier.width(6.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        noiseEventLogs.take(4).forEach { item ->
                            NoiseEventLogCardItem(
                                noiseType = item.type,
                                noiseTime = item.dateTime,
                                noiseDecibel = item.decibel,
                                noiseDuration = item.duration
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLogScreen() {
    ThemeProvider {
        LogScreen(
            todayNoiseCount = 5,
            todayNoiseCoundCap = "평소보다 12% 감소",
            recentAvg = 42,
            recentAvgCap = "주의단계 (오후 10시 이후)",
            recentPattern = "야간 반복 소음 주의",
            recentPatternCap = "최근 7일간 인근 세대에서 소음이 반복적으로 감지되었어요",
            onMoreClick = { }
        )
    }
}