package com.example.log.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.example.core.model.NoiseEventType
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.log.R

@Composable
fun NoiseEventLogCardItem(
    noiseType: NoiseEventType,
    noiseTime: String,
    noiseDecibel: Int,
    noiseDuration: Int
) {
    val noiseTypeText = when (noiseType) {
        NoiseEventType.IMPACT -> "충격 소음"
        NoiseEventType.DRAGGING -> "끄는 소리"
    }

    val iconRes = when (noiseType) {
        NoiseEventType.IMPACT -> R.drawable.ic_red_log
        NoiseEventType.DRAGGING -> R.drawable.ic_orange_log
    }

    val iconBackgroundColor = when (noiseType) {
        NoiseEventType.IMPACT -> Color(0xFFF2E4E2)
        NoiseEventType.DRAGGING -> Color(0xFFFAF3CC)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(LocalColorTheme.current.white),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(50))
                    .background(iconBackgroundColor)
                    .padding(horizontal = 8.dp, vertical = 9.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    modifier = Modifier.width(24.dp)
                )
            }

            Column {
                Text(
                    text = "$noiseTypeText 감지",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.black
                )

                Text(
                    text = noiseTime,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    color = LocalColorTheme.current.gray[600]
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "$noiseDecibel dB",
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = LocalColorTheme.current.black
            )

            Text(
                text = "${noiseDuration}초 지속",
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                color = LocalColorTheme.current.gray[600]
            )
        }
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewNoiseEventLogItemIMPACT() {
    ThemeProvider {
        NoiseEventLogCardItem(
            noiseType = NoiseEventType.IMPACT,
            noiseTime = "2026.03.27 16:32:57",
            noiseDecibel = 32,
            noiseDuration = 7
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewNoiseEventLogItemDRAGGING() {
    ThemeProvider {
        NoiseEventLogCardItem(
            noiseType = NoiseEventType.DRAGGING,
            noiseTime = "2026.03.27 16:32:57",
            noiseDecibel = 32,
            noiseDuration = 7
        )
    }
}