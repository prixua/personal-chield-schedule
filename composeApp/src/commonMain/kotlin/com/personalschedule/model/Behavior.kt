package com.personalschedule.model

import kotlinx.serialization.Serializable

@Serializable
data class Behavior(
    val startDate: String,
    val endDate: String,
    val description: String,
    val isPresent: Boolean
)
