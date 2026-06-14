package com.example.mediation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.mediation.R

enum class MediationStatus {
    WARNING,
    PENDING,
    COMPLETED
}

@Composable
fun MediationCardItem(
    status: MediationStatus,
    noiseType: String,
    title: String,
    requestDate: String,
    completedDate: String? = null,
    onItemClick: () -> Unit,
) {
    val statusText = when (status) {
        MediationStatus.WARNING -> "주의 필요"
        MediationStatus.PENDING -> "처리중"
        MediationStatus.COMPLETED -> "완료"
    }

    val statusBackgroundColor = when (status) {
        MediationStatus.WARNING -> LocalColorTheme.current.maincolor[300]
        MediationStatus.PENDING -> Color(0xFFF1F6FE)
        MediationStatus.COMPLETED -> Color(0xFFDCF9E6)
    }

    val statusTextColor = when (status) {
        MediationStatus.WARNING -> LocalColorTheme.current.white
        MediationStatus.PENDING -> Color(0xFF5E73F4)
        MediationStatus.COMPLETED -> Color(0xFF27944C)
    }

    val statusIcon = when (status) {
        MediationStatus.WARNING -> R.drawable.ic_white_clock
        MediationStatus.PENDING -> R.drawable.ic_blue_clock
        MediationStatus.COMPLETED -> R.drawable.ic_green_check
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(24.dp))
            .background(LocalColorTheme.current.white)
            .clickable { onItemClick() }
            .padding(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(statusBackgroundColor)
                    .padding(horizontal = 10.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Image(
                    painter = painterResource(statusIcon),
                    contentDescription = null,
                    modifier = Modifier.size(11.dp)
                )

                Text(
                    text = statusText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = statusTextColor
                )
            }

            if (status != MediationStatus.WARNING) {
                Text(
                    text = noiseType,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Light,
                    color = LocalColorTheme.current.gray[800]
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = LocalColorTheme.current.black
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "요청: ${requestDate}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = LocalColorTheme.current.gray[800]
            )

            Text(
                text = "처리: ${completedDate ?: "-"}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = LocalColorTheme.current.gray[800]
            )
        }
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewMediationCardItem_warning() {
    ThemeProvider {
        MediationCardItem(
            status = MediationStatus.WARNING,
            noiseType = "직접충격 소음",
            title = "매일 밤 11시경 윗집에서 뛰는 소리",
            requestDate = "2026-04-12",
            completedDate = "2026-04-13",
            onItemClick = { }
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewMediationCardItem_pending() {
    ThemeProvider {
        MediationCardItem(
            status = MediationStatus.PENDING,
            noiseType = "직접충격 소음",
            title = "매일 밤 11시경 윗집에서 뛰는 소리",
            requestDate = "2026-04-13",
            completedDate = null,
            onItemClick = { }
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewMediationCardItem_completed() {
    ThemeProvider {
        MediationCardItem(
            status = MediationStatus.COMPLETED,
            noiseType = "직접충격 소음",
            title = "매일 밤 11시경 윗집에서 뛰는 소리",
            requestDate = "2026-04-10",
            completedDate = "2026-04-13",
            onItemClick = { }
        )
    }
}