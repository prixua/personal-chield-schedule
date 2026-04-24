package com.personalschedule.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.personalschedule.model.ScheduleConfig
import com.personalschedule.scheduler.DaySchedule
import com.personalschedule.scheduler.ScheduleCalculator
import kotlinx.datetime.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleScreen(
    config: ScheduleConfig,
    darkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    val colors = if (darkMode) DarkColors else LightColors

    var selectedDate by remember {
        mutableStateOf(Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date)
    }
    var showDatePicker by remember { mutableStateOf(false) }

    val schedules = remember(selectedDate) {
        ScheduleCalculator.getScheduleForRange(config, selectedDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header row: title + dark mode toggle
        Box(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Minha Agenda Pessoal",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                letterSpacing = 0.5.sp,
                textAlign = TextAlign.Center,
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.headerBg, RoundedCornerShape(12.dp))
                    .padding(vertical = 14.dp, horizontal = 16.dp)
            )
            IconButton(
                onClick = onToggleDarkMode,
                modifier = Modifier.align(Alignment.CenterEnd)
            ) {
                Icon(
                    imageVector = if (darkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                    contentDescription = if (darkMode) "Modo claro" else "Modo escuro",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.textPrimary)
        ) {
            Text("Informe a data: ${selectedDate.formatDisplay()}")
        }

        Spacer(modifier = Modifier.height(20.dp))

        SectionLabel("Dias anteriores:", colors.textSecondary)
        schedules.take(2).forEach { DayCard(it, isSelected = false, colors = colors) }

        Spacer(modifier = Modifier.height(8.dp))

        SectionLabel("Dia escolhido:", colors.textSecondary)
        DayCard(schedules[2], isSelected = true, colors = colors)

        Spacer(modifier = Modifier.height(8.dp))

        SectionLabel("Dias posteriores:", colors.textSecondary)
        schedules.drop(3).forEach { DayCard(it, isSelected = false, colors = colors) }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDate
                .atStartOfDayIn(TimeZone.UTC)
                .toEpochMilliseconds()
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        selectedDate = Instant.fromEpochMilliseconds(millis)
                            .toLocalDateTime(TimeZone.UTC).date
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

// ── Color schemes ────────────────────────────────────────────────────────────

data class AppColors(
    val background: Color,
    val headerBg: Color,
    val cardSelected: Color,
    val cardOther: Color,
    val textOnSelected: Color,
    val textOnOther: Color,
    val textPrimary: Color,
    val textSecondary: Color
)

private val LightColors = AppColors(
    background    = Color(0xFFF5F5F5),
    headerBg      = Color(0xFF424242),
    cardSelected  = Color(0xFF424242),
    cardOther     = Color(0xFFEEEEEE),
    textOnSelected = Color.White,
    textOnOther   = Color(0xFF616161),
    textPrimary   = Color(0xFF212121),
    textSecondary = Color(0xFF9E9E9E)
)

private val DarkColors = AppColors(
    background    = Color(0xFF121212),
    headerBg      = Color(0xFF1E1E1E),
    cardSelected  = Color(0xFF90CAF9),
    cardOther     = Color(0xFF2C2C2C),
    textOnSelected = Color(0xFF121212),
    textOnOther   = Color(0xFFCFCFCF),
    textPrimary   = Color(0xFFE0E0E0),
    textSecondary = Color(0xFF757575)
)

// ── Composables ──────────────────────────────────────────────────────────────

@Composable
private fun SectionLabel(text: String, color: Color) {
    Text(
        text = text,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        color = color,
        modifier = Modifier.padding(bottom = 4.dp)
    )
}

@Composable
private fun DayCard(daySchedule: DaySchedule, isSelected: Boolean, colors: AppColors) {
    val bgColor   = if (isSelected) colors.cardSelected else colors.cardOther
    val textColor = if (isSelected) colors.textOnSelected else colors.textOnOther
    val weight    = if (isSelected) FontWeight.Bold else FontWeight.Normal

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Text(
                text = "${daySchedule.date.formatDisplay()} - ${daySchedule.date.dayName()}",
                color = textColor,
                fontWeight = weight,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = daySchedule.elieserEntry.displayText,   color = textColor, fontWeight = weight, fontSize = 13.sp)
            Text(text = daySchedule.claudiaEntry.displayText,   color = textColor, fontWeight = weight, fontSize = 13.sp)
            Text(text = daySchedule.eleuterioEntry.displayText, color = textColor, fontWeight = weight, fontSize = 13.sp)
        }
    }
}

private fun LocalDate.formatDisplay(): String =
    "${dayOfMonth.toString().padStart(2, '0')}/${monthNumber.toString().padStart(2, '0')}/${year}"

private fun LocalDate.dayName(): String = when (dayOfWeek) {
    DayOfWeek.MONDAY    -> "Segunda-feira"
    DayOfWeek.TUESDAY   -> "Terça-feira"
    DayOfWeek.WEDNESDAY -> "Quarta-feira"
    DayOfWeek.THURSDAY  -> "Quinta-feira"
    DayOfWeek.FRIDAY    -> "Sexta-feira"
    DayOfWeek.SATURDAY  -> "Sábado"
    DayOfWeek.SUNDAY    -> "Domingo"
    else -> ""
}


