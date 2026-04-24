package com.personalschedule.model

import kotlinx.serialization.Serializable

@Serializable
data class ScheduleConfig(
    val elieser: PersonConfig,
    val claudia: PersonConfig,
    val eleuterio: PersonConfig
)
