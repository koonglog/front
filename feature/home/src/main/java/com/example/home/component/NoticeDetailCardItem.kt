package com.example.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.home.R

@Composable
fun NoticeDetailCardItem(
    title: String,
    date: String,
    content: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(24.dp),
                ambientColor = Color.Black.copy(alpha = 0.10f),
                spotColor = Color.Black.copy(alpha = 0.10f)
            )
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
            .background(LocalColorTheme.current.white)
            .padding(horizontal = 25.dp, vertical = 20.dp)
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = LocalColorTheme.current.black
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_calendar),
                contentDescription = null,
                modifier = Modifier.size(15.dp)
            )

            Text(
                text = date,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = LocalColorTheme.current.gray[800]
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(LocalColorTheme.current.gray[200])
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = content,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 20.sp,
            color = LocalColorTheme.current.gray[800]
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewNoticeDetailCardItem() {
    ThemeProvider {
        NoticeDetailCardItem(
            title = "층간소음 관련 안내 및 협조 요청",
            date = "2026.04.13",
            content = "안녕하세요. 캡스톤아파트 관리사무소입니다.\n\n층간소음 관련 안내드립니다."
        )
    }
}