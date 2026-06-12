package com.example.home.screen

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider
import com.example.home.R

@Composable
fun NoiseMeasurementScreen(
    onBack: () -> Unit
) {
    val imageWidth = 198.dp
    val imageHeight = 200.dp
    val imageCount = 4

    val density = LocalDensity.current

    val imageWidthPx = with(density) {
        imageWidth.toPx()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "measuring_animation")

    val offsetX = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -imageWidthPx,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "measuring_offset"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalColorTheme.current.white),
        horizontalAlignment = Alignment.CenterHorizontally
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
                text = "소음 측정하기",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = LocalColorTheme.current.black,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Spacer(modifier = Modifier.height(130.dp))

        Text(
            text = "10초간 소음을 측정 중입니다",
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = LocalColorTheme.current.black,
        )

        Box(
            modifier = Modifier
                .padding(top = 51.dp)
                .align(Alignment.CenterHorizontally)
                .size(200.dp)
                .clip(RoundedCornerShape(50))
                .border(1.dp, LocalColorTheme.current.gray[200], RoundedCornerShape(50))
                .clipToBounds()
        ) {
            Row(
                modifier = Modifier
                    .requiredWidth(imageWidth * imageCount)
                    .height(imageHeight)
                    .graphicsLayer {
                        translationX = offsetX.value
                    },
                horizontalArrangement = Arrangement.spacedBy(0.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(imageCount) {
                    Image(
                        painter = painterResource(R.drawable.ic_measuring),
                        contentDescription = null,
                        modifier = Modifier
                            .width(imageWidth)
                            .height(imageHeight)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNoiseMeasurementScreen() {
    ThemeProvider {
        NoiseMeasurementScreen(
            onBack = { }
        )
    }
}