package com.example.koonglog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.example.design.theme.ThemeProvider
import com.example.koonglog.component.NavigationBar
import com.example.koonglog.component.NavigationItem

data class NavigationBarProp(
    val currentNavigationItem: NavigationItem?,
    val onNavigate: (NavigationItem) -> Unit,
)

@Composable
fun MainScreen(
    navigationBarProp: NavigationBarProp?,
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // 화면
            Box(
                modifier = Modifier.weight(1f)
            ) {
                content()
            }

            if (navigationBarProp != null) {
                NavigationBar(
                    currentNavigationItem = navigationBarProp.currentNavigationItem,
                    onNavigate = navigationBarProp.onNavigate,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    var currentNavigationItem by remember { mutableStateOf(NavigationItem.HOME) }

    ThemeProvider {
        MainScreen(
            navigationBarProp = NavigationBarProp(
                currentNavigationItem = currentNavigationItem,
                onNavigate = { currentNavigationItem = it },
            ),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = "테스트")
            }
        }
    }
}