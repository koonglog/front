package com.example.home.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.core.model.NoticeItem
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.home.R
import com.example.home.component.NoticeCardItem
import com.example.home.mock.NoticeDummyData

@Composable
fun NoticeListScreen(
    noticeItems: List<NoticeItem>,
    onBack: () -> Unit,
    onNoticeClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalColorTheme.current.white)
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
                text = "공지사항",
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
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            noticeItems.forEach { notice ->
                NoticeCardItem(
                    title = notice.title,
                    date = notice.date,
                    onClick = { onNoticeClick(notice.id) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNoticeListScreen() {
    ThemeProvider {
        NoticeListScreen(
            noticeItems = NoticeDummyData.noticeItems,
            onBack = {},
            onNoticeClick = {}
        )
    }
}