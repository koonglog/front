package com.example.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.home.R

@Composable
fun NoticeCardItem(
    title: String,
    date: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
            .background(LocalColorTheme.current.white)
            .clickable { onClick() }
            .padding(horizontal = 25.dp, vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black
            )

            Image(
                painter = painterResource(R.drawable.ic_goto),
                contentDescription = null,
                modifier = Modifier.height(15.dp)
            )
        }

        Text(
            text = date,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = LocalColorTheme.current.black
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewNoticeItem() {
    ThemeProvider {
        NoticeCardItem(
            title = "프리뷰용 공지 제목",
            date = "2026.05.24",
            onClick = {}
        )
    }
}