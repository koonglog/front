package com.example.log.mock

import com.example.core.model.NoiseEventLogItem
import com.example.core.model.NoiseEventType

object NoiseEventLogDummyData {
    val noiseEventLogItems = listOf(
        NoiseEventLogItem(
            id = 1,
            type = NoiseEventType.IMPACT,
            title = "충격 소음 감지",
            dateTime = "2026.03.27 16:32:57",
            decibel = 32,
            duration = 7
        ),
        NoiseEventLogItem(
            id = 2,
            type = NoiseEventType.DRAGGING,
            title = "끄는 소리 감지",
            dateTime = "2026.04.06 16:35:19",
            decibel = 65,
            duration = 10
        ),
        NoiseEventLogItem(
            id = 3,
            type = NoiseEventType.DRAGGING,
            title = "끄는 소리 감지",
            dateTime = "2026.03.27 16:32:57",
            decibel = 32,
            duration = 7
        ),
        NoiseEventLogItem(
            id = 4,
            type = NoiseEventType.DRAGGING,
            title = "끄는 소리 감지",
            dateTime = "2026.03.27 16:32:57",
            decibel = 32,
            duration = 7
        ),
        NoiseEventLogItem(
            id = 5,
            type = NoiseEventType.IMPACT,
            title = "충격 소음 감지",
            dateTime = "2026.03.27 16:32:57",
            decibel = 32,
            duration = 7
        ),
        NoiseEventLogItem(
            id = 6,
            type = NoiseEventType.DRAGGING,
            title = "끄는 소리 감지",
            dateTime = "2026.04.06 16:35:19",
            decibel = 65,
            duration = 10
        ),
        NoiseEventLogItem(
            id = 7,
            type = NoiseEventType.IMPACT,
            title = "충격 소음 감지",
            dateTime = "2026.03.27 16:32:57",
            decibel = 32,
            duration = 7
        )
    )
}