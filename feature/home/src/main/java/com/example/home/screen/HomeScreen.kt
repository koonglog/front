package com.example.home.screen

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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.core.model.NoticeItem
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.design.tob.bar.TopBar
import com.example.home.R
import com.example.home.component.NoticeCardItem
import com.example.home.mock.NoticeDummyData

@Composable
fun HomeScreen(
    noticeItems: List<NoticeItem>,
    onNoticeMoreClick: () -> Unit,
    onNoticeClick: (Int) -> Unit,
    onNoiseMeasurementClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalColorTheme.current.white)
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
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp)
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
                        .clickable { onNoiseMeasurementClick() },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_black_log),
                        contentDescription = null,
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "소음 측정하기",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "중재 진행 상태",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black
                    )

                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Color(0xFFDCF9E6))
                            .padding(4.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_message),
                            contentDescription = null,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, LocalColorTheme.current.gray[200],RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "2026.04.28 중재건",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = LocalColorTheme.current.black
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "조율 중",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = LocalColorTheme.current.black
                        )

                        Text(
                            text = "세대 응답 대기",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color(0xFF5E73F4),
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFF1F6FE))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "우리 아파트 공지사항",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = LocalColorTheme.current.black
                    )

                    Row(
                        modifier = Modifier.clickable {
                            onNoticeMoreClick()
                        },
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
                            painter = painterResource(R.drawable.ic_goto),
                            contentDescription = null,
                            modifier = Modifier.height(12.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    noticeItems.take(3).forEach { notice ->
                        NoticeCardItem(
                            title = notice.title,
                            date = notice.date,
                            onClick = { onNoticeClick(notice.id) }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen() {
    ThemeProvider {
        HomeScreen(
            noticeItems = NoticeDummyData.noticeItems,
            onNoticeMoreClick = {},
            onNoticeClick = {},
            onNoiseMeasurementClick = {}
        )
    }
}