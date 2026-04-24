package com.personalschedule.model

import kotlinx.serialization.Serializable

/**
 * Configuration for a single person's schedule.
 *
 * [displayMode] controls how each day's entry is rendered:
 *   - "presence" → "[displayName] está COM/SEM [presenceLabel]" based on [Behavior.isPresent]
 *   - "description" → uses [Behavior.description] directly
 */
@Serializable
data class PersonConfig(
    val displayName: String,
    val displayMode: String,
    val presenceLabel: String = "",
    val behaviors: List<Behavior>
)
