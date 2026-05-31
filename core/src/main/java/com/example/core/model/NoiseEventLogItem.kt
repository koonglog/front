package com.example.core.model

data class NoiseEventLogItem(
    val id: Int,
    val type: NoiseEventType,
    val title: String,
    val dateTime: String,
    val decibel: Int,
    val duration: Int
)

enum class NoiseEventType {
    IMPACT,
    DRAGGING
}