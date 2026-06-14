package com.example.log.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.model.NoiseEventLogItem
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.log.R
import com.example.log.component.NoiseEventLogCardItem
import com.example.log.mock.NoiseEventLogDummyData

@Composable
fun LogListScreen(
    noiseEventLogs: List<NoiseEventLogItem> = NoiseEventLogDummyData.noiseEventLogItems,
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
                text = "최근 이벤트 로그",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            noiseEventLogs.forEach { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
                        .background(LocalColorTheme.current.white)
                        .padding(horizontal = 30.dp, vertical = 20.dp)
                ) {
                    NoiseEventLogCardItem(
                        noiseType = item.type,
                        noiseTime = item.dateTime,
                        noiseDecibel = item.decibel,
                        noiseDuration = item.duration
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(70.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLogListScreen() {
    ThemeProvider {
        LogListScreen(
            onBack = { }
        )
    }
}