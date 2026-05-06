package com.example.design.theme.color

import androidx.compose.ui.graphics.Color

sealed class ThemeColorScheme(
    val maincolor: ColorMap = ColorMap(
        100 to Color(0xFFFFB070),
        200 to Color(0xFFFF9137),
        300 to Color(0xFFFA7000),
    ),

    val gray: ColorMap = ColorMap(
        100 to Color(0xFFF5F6F9),
        200 to Color(0xFFE9EAEE),
        300 to Color(0xFFD7D9DF),
        400 to Color(0xFFB7B9BF),
        500 to Color(0xFFA1A3A9),
        600 to Color(0xFF87898F),
        700 to Color(0xFF5F6167),
        800 to Color(0xFF43454B),
    ),

    val black: Color = Color(0xFF000208),
    val white: Color = Color(0xFFFFFFFF),
    val positive: Color = Color(0xFF35DF79),
    val negative: Color = Color(0xFFFF5E5E),
)