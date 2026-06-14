package com.example.mediation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.design.tob.bar.TopBar
import com.example.mediation.R

@Composable
fun MediationScreen(
    pendingMediation: Int,
    completedMediation: Int,
    onNewMediationClick: () -> Unit,
    onReceiveMoreClick: () -> Unit,
    onSendMoreClick: () -> Unit,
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
                .padding(top = 23.dp, start = 20.dp, end = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(LocalColorTheme.current.maincolor[300])
                    .clickable { onNewMediationClick() }
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(LocalColorTheme.current.maincolor[200])
                        .padding(14.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_white_plus),
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(
                        text = "새 중재 요청",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LocalColorTheme.current.white
                    )

                    Text(
                        text = "AI가 중립적인 메시지를 작성해드립니다",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.white
                    )
                }

                Image(
                    painter = painterResource(R.drawable.ic_white_goto),
                    contentDescription = null,
                    modifier = Modifier.width(9.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 23.97.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 20.dp, vertical = 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFF1F6FE))
                            .padding(10.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_blue_clock),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "진행중",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.gray[800]
                        )

                        Text(
                            text = pendingMediation.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF5E73F4)
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 20.dp, vertical = 15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFDCF9E6))
                            .padding(10.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_green_check),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "완료",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.gray[800]
                        )

                        Text(
                            text = completedMediation.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF27944C)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 21.03.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "받은 중재 요청",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black
                    )

                    Row(
                        modifier = Modifier.clickable { onReceiveMoreClick() },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "더보기",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.gray[600]
                        )

                        Image(
                            painter = painterResource(R.drawable.ic_gray_goto),
                            contentDescription = null,
                            modifier = Modifier.size(9.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .clickable {  }
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(LocalColorTheme.current.maincolor[300])
                            .padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_white_clock),
                            contentDescription = null,
                            modifier = Modifier.size(11.dp)
                        )

                        Text(
                            text = "주의 필요",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = LocalColorTheme.current.white
                        )
                    }

                    Text(
                        text = "매일 밤 11시경 윗집에서 뛰는 소리",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black,
                        modifier = Modifier.padding(top = 10.dp)
                    )

                    Text(
                        text = "요청: 2026.04.28",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.gray[800],
                        modifier = Modifier.padding(top = 15.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 21.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "보낸 중재 요청",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black
                    )

                    Row(
                        modifier = Modifier.clickable { onSendMoreClick() },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "더보기",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.gray[600]
                        )

                        Image(
                            painter = painterResource(R.drawable.ic_gray_goto),
                            contentDescription = null,
                            modifier = Modifier.size(9.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .clickable {  }
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFFF1F6FE))
                            .padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_blue_clock),
                            contentDescription = null,
                            modifier = Modifier.size(11.dp)
                        )

                        Text(
                            text = "처리중",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF5E73F4)
                        )
                    }

                    Text(
                        text = "매일 밤 11시경 윗집에서 뛰는 소리",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black,
                        modifier = Modifier.padding(top = 10.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "요청: 2026.04.28",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.gray[800],
                            modifier = Modifier.padding(top = 15.dp)
                        )

                        Text(
                            text = "처리: -",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = LocalColorTheme.current.gray[800],
                            modifier = Modifier.padding(top = 15.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMediationScreen() {
    ThemeProvider {
        MediationScreen(
            pendingMediation = 1,
            completedMediation = 2,
            onNewMediationClick = { },
            onReceiveMoreClick = { },
            onSendMoreClick = { }
        )
    }
}