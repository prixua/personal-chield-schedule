package com.personalschedule.scheduler

import com.personalschedule.model.Behavior
import com.personalschedule.model.PersonConfig
import com.personalschedule.model.ScheduleConfig
import kotlinx.datetime.LocalDate

data class ScheduleEntry(
    val displayText: String,
    val isPresent: Boolean
)

data class DaySchedule(
    val date: LocalDate,
    val elieserEntry: ScheduleEntry,
    val claudiaEntry: ScheduleEntry,
    val eleuterioEntry: ScheduleEntry
)

object ScheduleCalculator {

    fun getScheduleForRange(
        config: ScheduleConfig,
        centerDate: LocalDate,
        daysBefore: Int = 2,
        daysAfter: Int = 2
    ): List<DaySchedule> {
        return (-daysBefore..daysAfter).map { offset ->
            val date = LocalDate.fromEpochDays(centerDate.toEpochDays() + offset)
            DaySchedule(
                date = date,
                elieserEntry = getEntryForDate(config.elieser, date),
                claudiaEntry = getEntryForDate(config.claudia, date),
                eleuterioEntry = getEntryForDate(config.eleuterio, date)
            )
        }
    }

    private fun getEntryForDate(person: PersonConfig, date: LocalDate): ScheduleEntry {
        val behavior = getBehaviorForDate(person.behaviors, date)
        val displayText = when (person.displayMode) {
            "presence" -> if (behavior.isPresent)
                "${person.displayName} está COM ${person.presenceLabel}"
            else
                "${person.displayName} está SEM ${person.presenceLabel}"
            else -> behavior.description
        }
        return ScheduleEntry(displayText = displayText, isPresent = behavior.isPresent)
    }

    /**
     * Finds the behavior for a given date by cycling through the behaviors list.
     *
     * The cycle total is the sum of durations of all behaviors.
     * Days before the start of the first behavior are handled via modulo arithmetic.
     */
    private fun getBehaviorForDate(behaviors: List<Behavior>, date: LocalDate): Behavior {
        val firstDate = LocalDate.parse(behaviors.first().startDate)

        val totalCycleDays = behaviors.sumOf { b ->
            val start = LocalDate.parse(b.startDate)
            val end = LocalDate.parse(b.endDate)
            end.toEpochDays() - start.toEpochDays() + 1
        }

        val daysSinceStart = date.toEpochDays() - firstDate.toEpochDays()
        val cyclePosition = ((daysSinceStart % totalCycleDays) + totalCycleDays) % totalCycleDays

        var accumulated = 0
        for (behavior in behaviors) {
            val start = LocalDate.parse(behavior.startDate)
            val end = LocalDate.parse(behavior.endDate)
            val duration = end.toEpochDays() - start.toEpochDays() + 1
            if (cyclePosition < accumulated + duration) {
                return behavior
            }
            accumulated += duration
        }
        return behaviors.last()
    }
}
