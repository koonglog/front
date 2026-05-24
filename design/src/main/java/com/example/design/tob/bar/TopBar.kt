package com.example.design.tob.bar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.design.R
import com.example.design.theme.LocalColorTheme
import com.example.design.theme.ThemeProvider

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(LocalColorTheme.current.white)
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )

            Image(
                painter = painterResource(R.drawable.ic_logo_name),
                contentDescription = null,
                modifier = Modifier.height(16.dp)
            )
        }

        Image(
            painter = painterResource(R.drawable.ic_alarm),
            contentDescription = null,
            modifier = Modifier.height(26.dp)
        )
    }
}

@Preview(showBackground = false)
@Composable
fun PreviewTopBar() {
    ThemeProvider {
        TopBar()
    }
}