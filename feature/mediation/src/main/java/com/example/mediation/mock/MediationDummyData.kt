package com.example.mediation.mock

import com.example.mediation.component.MediationStatus

data class MediationCardMockItem(
    val id: Int,
    val status: MediationStatus,
    val noiseType: String,
    val title: String,
    val requestDate: String,
    val completedDate: String? = null,
    val aiMediationMessage: String,
    val quietStartTime: String? = null,
    val quietEndTime: String? = null
)

object MediationDummyData {
    val receivedMediationItems = listOf(
        MediationCardMockItem(
            id = 1,
            status = MediationStatus.WARNING,
            noiseType = "직접충격 소음",
            title = "매일 밤 11시경 윗집에서 뛰는 소리",
            requestDate = "2026-04-13",
            completedDate = "2026-04-15",
            aiMediationMessage = """
안녕하세요. 최근 밤 11시경 반복적으로 뛰는 소리와 같은 충격음이 발생하고 있어 생활에 불편을 겪고 있습니다.

특히 야간 시간대에는 작은 소리도 크게 느껴질 수 있어, 해당 시간대에는 발걸음이나 생활 소음을 조금만 주의해주시면 감사하겠습니다.
            """.trimIndent(),
            quietStartTime = "22:00",
            quietEndTime = "06:00"
        ),
        MediationCardMockItem(
            id = 2,
            status = MediationStatus.WARNING,
            noiseType = "공기전달 소음",
            title = "늦은 밤 TV 소리와 대화 소리가 반복적으로 들림",
            requestDate = "2026-04-15",
            completedDate = "2026-04-18",
            aiMediationMessage = """
안녕하세요. 늦은 밤 시간대에 TV 소리와 대화 소리가 반복적으로 들려 생활에 불편함이 있습니다.

입주민 간 편안한 생활을 위해 야간에는 음량을 조금 낮춰주시거나 창문을 닫고 생활해주시면 감사하겠습니다.
            """.trimIndent(),
            quietStartTime = "23:00",
            quietEndTime = "07:00"
        ),
        MediationCardMockItem(
            id = 3,
            status = MediationStatus.WARNING,
            noiseType = "직접충격 소음",
            title = "새벽 시간대 의자 끄는 소리와 쿵쿵거리는 소리",
            requestDate = "2026-04-18",
            completedDate = "2026-04-21",
            aiMediationMessage = """
안녕하세요. 새벽 시간대에 의자를 끄는 소리와 쿵쿵거리는 충격음이 반복적으로 발생하고 있습니다.

해당 시간에는 휴식을 취하는 세대가 많으므로, 가구 이동이나 큰 충격음이 발생하지 않도록 주의 부탁드립니다.
            """.trimIndent(),
            quietStartTime = "00:00",
            quietEndTime = "06:00"
        )
    )

    val sentMediationItems = listOf(
        MediationCardMockItem(
            id = 11,
            status = MediationStatus.PENDING,
            noiseType = "직접충격 소음",
            title = "늦은 밤 물건 떨어지는 소리가 반복됨",
            requestDate = "2026-05-06",
            completedDate = null,
            aiMediationMessage = """
안녕하세요. 늦은 밤 물건이 떨어지는 듯한 소리가 반복적으로 들려 불편함을 겪고 있습니다.

야간 시간대에는 작은 충격음도 크게 전달될 수 있어 물건 이동이나 정리 시 조금만 주의해주시면 감사하겠습니다.
        """.trimIndent(),
            quietStartTime = null,
            quietEndTime = null
        ),
        MediationCardMockItem(
            id = 10,
            status = MediationStatus.COMPLETED,
            noiseType = "직접충격 소음",
            title = "주말마다 발망치 소리가 지속적으로 발생",
            requestDate = "2026-05-04",
            completedDate = "2026-05-05",
            aiMediationMessage = """
안녕하세요. 주말마다 발걸음으로 인한 충격음이 지속적으로 발생하고 있습니다.

휴식 시간대에는 발걸음 소리가 크게 전달될 수 있어 조금만 주의 부탁드립니다.
        """.trimIndent(),
            quietStartTime = "22:00",
            quietEndTime = "07:00"
        ),
        MediationCardMockItem(
            id = 9,
            status = MediationStatus.PENDING,
            noiseType = "공기전달 소음",
            title = "새벽 시간대 큰 대화 소리가 반복됨",
            requestDate = "2026-05-01",
            completedDate = null,
            aiMediationMessage = """
안녕하세요. 새벽 시간대에 큰 대화 소리가 반복적으로 들려 수면에 불편을 겪고 있습니다.

늦은 시간에는 대화 소리를 조금 낮춰주시거나 창문을 닫고 생활해주시면 감사하겠습니다.
        """.trimIndent(),
            quietStartTime = null,
            quietEndTime = null
        ),
        MediationCardMockItem(
            id = 8,
            status = MediationStatus.COMPLETED,
            noiseType = "공기전달 소음",
            title = "밤늦게 악기 연주 소리가 들림",
            requestDate = "2026-04-28",
            completedDate = "2026-04-29",
            aiMediationMessage = """
안녕하세요. 밤늦은 시간대에 악기 연주 소리가 들려 휴식에 어려움을 겪고 있습니다.

가능하다면 늦은 시간에는 연주를 자제하거나 방음에 신경 써주시면 감사하겠습니다.
        """.trimIndent(),
            quietStartTime = "22:00",
            quietEndTime = "07:00"
        ),
        MediationCardMockItem(
            id = 7,
            status = MediationStatus.COMPLETED,
            noiseType = "직접충격 소음",
            title = "아침마다 가구를 끄는 소리가 들림",
            requestDate = "2026-04-25",
            completedDate = "2026-04-26",
            aiMediationMessage = """
안녕하세요. 아침 시간대에 가구를 끄는 소리가 반복적으로 들려 불편함이 있었습니다.

해당 세대에 안내가 전달되었고, 가구 이동 시 소음 방지 패드를 사용하는 방향으로 협의되었습니다.
        """.trimIndent(),
            quietStartTime = "06:00",
            quietEndTime = "08:00"
        ),
        MediationCardMockItem(
            id = 6,
            status = MediationStatus.COMPLETED,
            noiseType = "직접충격 소음",
            title = "밤 시간대 쿵쿵거리는 충격음 발생",
            requestDate = "2026-04-23",
            completedDate = "2026-04-24",
            aiMediationMessage = """
안녕하세요. 밤 시간대에 쿵쿵거리는 충격음이 반복적으로 발생하고 있습니다.

생활 소음일 수 있으나, 야간에는 소리가 더 크게 전달될 수 있어 주의를 부탁드립니다.
        """.trimIndent(),
            quietStartTime = "22:00",
            quietEndTime = "06:00"
        ),
        MediationCardMockItem(
            id = 5,
            status = MediationStatus.COMPLETED,
            noiseType = "공기전달 소음",
            title = "야간 음악 소리가 크게 들림",
            requestDate = "2026-04-21",
            completedDate = "2026-04-22",
            aiMediationMessage = """
안녕하세요. 야간 시간대에 음악 소리가 크게 들려 휴식에 어려움이 있었습니다.

관리사무소를 통해 안내가 전달되었으며, 이후 야간 시간대 음량 조절에 협조하기로 하였습니다.
        """.trimIndent(),
            quietStartTime = "22:00",
            quietEndTime = "07:00"
        ),
        MediationCardMockItem(
            id = 4,
            status = MediationStatus.COMPLETED,
            noiseType = "직접충격 소음",
            title = "아이들이 뛰는 소리가 반복적으로 발생",
            requestDate = "2026-04-20",
            completedDate = "2026-04-21",
            aiMediationMessage = """
안녕하세요. 최근 실내에서 아이들이 뛰는 듯한 소리가 반복적으로 들려 생활에 불편을 겪고 있습니다.

서로 편안한 생활을 위해 실내 활동 시 바닥 충격음이 줄어들 수 있도록 조금만 신경 써주시면 감사하겠습니다.
        """.trimIndent(),
            quietStartTime = "21:00",
            quietEndTime = "07:00"
        )
    )
}