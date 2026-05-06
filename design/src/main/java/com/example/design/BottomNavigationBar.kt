package com.example.design

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.color.Basic
import com.example.design.theme.font.Pretendard

enum class NavigationItem(
    val title: String,
    @DrawableRes val icon: Int,
) {
    HOME(
        title = "홈",
        icon = R.drawable.ic_home
    ),
    LOG(
        title = "파일",
        icon = R.drawable.ic_log
    ),
    MEDIATION(
        title = "큐레이션",
        icon = R.drawable.ic_mediation
    ),
    MY_PAGE(
        title = "마이",
        icon = R.drawable.ic_mypage
    )
}

@Composable
fun BottomNavigationBar(
    selectedTab: NavigationItem,
    onTabSelected: (NavigationItem) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter
    ) {
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawLine(
                        color = Color(0xFFEDEDED), // 상단 테두리 색상
                        start = Offset(0f, 0f), // 좌측 상단에서 시작
                        end = Offset(size.width, 0f), // 우측 상단까지 선을 그림
                        strokeWidth = 1.dp.toPx() // 테두리 두께
                    )
                },
            containerColor = Color.White
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp), // 내부 아이콘들만 좌우 패딩 적용
                horizontalArrangement = Arrangement.SpaceBetween // 균등 분배
            ) {
                listOf(
                    NavigationItem.HOME,
                    NavigationItem.LOG,
                    NavigationItem.MEDIATION,
                    NavigationItem.MY_PAGE,
                ).forEach { item ->
                    NavigationBarItem(
                        selected = selectedTab == item,
                        onClick = { onTabSelected(item) },
                        icon = {
                            Icon(
                                painterResource(id = item.icon),
                                contentDescription = item.title,
                                modifier = Modifier
                                    .width(26.dp)
                                    .height(26.dp)
                                    .graphicsLayer(alpha = 0.99f)
                                    .drawWithCache {
                                        onDrawWithContent {
                                            drawContent()

                                            if (selectedTab == item) {
                                                drawRect(
                                                    color = Basic.maincolor[200],
                                                    blendMode = BlendMode.SrcIn
                                                )
                                            }
                                        }
                                    },
                                tint = Color.Unspecified
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                fontSize = 12.sp,
                                fontFamily = Pretendard.font,
                                fontWeight = FontWeight.Normal,
                                style = if (selectedTab == item) {
                                    TextStyle(color = Basic.maincolor[200])
                                } else {
                                    TextStyle(color = LocalColorTheme.current.gray[400])
                                }
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent
                        ),
                        interactionSource = null,
                    )
                }
            }
        }
    }
}