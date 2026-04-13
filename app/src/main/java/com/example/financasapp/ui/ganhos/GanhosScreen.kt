package com.example.financasapp.ui.ganhos

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.financasapp.ui.components.formatChartLabel
import com.example.financasapp.ui.components.formatCurrency
import com.example.financasapp.ui.components.formatMonthYear
import com.example.financasapp.ui.theme.IncomeGreen
import com.example.financasapp.ui.theme.IncomeGradientEnd
import com.example.financasapp.ui.theme.IncomeGradientStart
import com.example.financasapp.ui.theme.IncomeGreenSurface
import com.example.financasapp.ui.theme.OnGradientMuted
import com.example.financasapp.ui.theme.OnGradientPrimary
import com.example.financasapp.ui.theme.OnGradientSecondary
import com.example.financasapp.viewmodel.GanhosEvent
import com.example.financasapp.viewmodel.GanhosUiState
import java.util.Calendar

private val MONTH_NAMES = listOf("Jan","Fev","Mar","Abr","Mai","Jun","Jul","Ago","Set","Out","Nov","Dez")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GanhosScreen(
    uiState: GanhosUiState,
    onEvent: (GanhosEvent) -> Unit
) {
    val currentYear = Calendar.getInstance().get(Calendar.YEAR)
    val availableYears = remember(uiState.ganhos) {
        val years = uiState.ganhos.map { it.year }.distinct().sorted()
        if (years.isEmpty()) listOf(currentYear) else years
    }
    var chartYear by remember(availableYears) { mutableStateOf(availableYears.last()) }

    val monthlyTotals = remember(uiState.ganhos, chartYear) {
        (1..12).map { month ->
            uiState.ganhos.filter { it.month == month && it.year == chartYear }.sumOf { it.amount }
        }
    }

    val listState = rememberLazyListState()
    var showMonthMenu by remember { mutableStateOf(false) }
    var showYearMenu  by remember { mutableStateOf(false) }
    val yearOptions = remember(availableYears, currentYear) {
        val minYear = minOf(2000, availableYears.minOrNull() ?: 2000)
        val maxYear = maxOf(currentYear + 20, availableYears.maxOrNull() ?: currentYear)
        (minYear..maxYear).toList().sortedDescending()
    }

    LaunchedEffect(uiState.editingId) {
        if (uiState.editingId != null) listState.animateScrollToItem(0)
    }

    LazyColumn(
        state         = listState,
        modifier      = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // ── Banner com gradiente ─────────────────────────────────────────────
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(IncomeGradientStart, IncomeGradientEnd)))
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = null,
                            tint     = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text       = "Ganhos e Receitas",
                            style      = MaterialTheme.typography.titleLarge,
                            color      = OnGradientPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text  = "Registre seus ganhos mensais",
                            style = MaterialTheme.typography.bodySmall,
                            color = OnGradientMuted
                        )
                    }
                }
                HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text  = "Total do mes atual:",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnGradientMuted
                    )
                    Text(
                        text       = formatCurrency(uiState.totalMesAtual),
                        style      = MaterialTheme.typography.titleSmall,
                        color      = OnGradientSecondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // ── Formulario ───────────────────────────────────────────────────────
        item {
            Card(
                modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape     = RoundedCornerShape(16.dp),
                colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Cabecalho do formulario
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(20.dp)
                                .background(IncomeGreen, RoundedCornerShape(2.dp))
                        )
                        Text(
                            text       = if (uiState.editingId == null) "Novo ganho" else "Editar ganho",
                            style      = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                    val fieldShape = RoundedCornerShape(12.dp)
                    OutlinedTextField(
                        value         = uiState.valorInput,
                        onValueChange = { onEvent(GanhosEvent.OnValorChange(it)) },
                        label         = { Text("Valor") },
                        placeholder   = { Text("Ex: 3.000,21") },
                        shape         = fieldShape,
                        singleLine    = true,
                        leadingIcon   = { Icon(Icons.Filled.AttachMoney, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier      = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value         = uiState.descricaoInput,
                        onValueChange = { onEvent(GanhosEvent.OnDescricaoChange(it)) },
                        label         = { Text("Descricao") },
                        placeholder   = { Text("Ex: Salario, freelas, bonus") },
                        shape         = fieldShape,
                        singleLine    = true,
                        leadingIcon   = { Icon(Icons.Filled.Description, contentDescription = null) },
                        modifier      = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value         = uiState.mesInput,
                            onValueChange = {},
                            label         = { Text("Mes") },
                            placeholder   = { Text("MM") },
                            shape         = fieldShape,
                            singleLine    = true,
                            readOnly      = true,
                            leadingIcon   = {
                                Box {
                                    IconButton(onClick = { showMonthMenu = true }) {
                                        Icon(Icons.Filled.CalendarMonth, contentDescription = "Selecionar mes")
                                    }
                                    DropdownMenu(expanded = showMonthMenu, onDismissRequest = { showMonthMenu = false }) {
                                        MONTH_NAMES.forEachIndexed { index, name ->
                                            DropdownMenuItem(
                                                text    = { Text(name) },
                                                onClick = {
                                                    onEvent(GanhosEvent.OnMesChange((index + 1).toString()))
                                                    showMonthMenu = false
                                                }
                                            )
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value         = uiState.anoInput,
                            onValueChange = {},
                            label         = { Text("Ano") },
                            placeholder   = { Text("AAAA") },
                            shape         = fieldShape,
                            singleLine    = true,
                            readOnly      = true,
                            leadingIcon   = {
                                Box {
                                    IconButton(onClick = { showYearMenu = true }) {
                                        Icon(Icons.Filled.CalendarMonth, contentDescription = "Selecionar ano")
                                    }
                                    DropdownMenu(expanded = showYearMenu, onDismissRequest = { showYearMenu = false }) {
                                        yearOptions.forEach { year ->
                                            DropdownMenuItem(
                                                text    = { Text(year.toString()) },
                                                onClick = {
                                                    onEvent(GanhosEvent.OnAnoChange(year.toString()))
                                                    showYearMenu = false
                                                }
                                            )
                                        }
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onEvent(GanhosEvent.Save) },
                            modifier = Modifier.weight(1f),
                            colors   = ButtonDefaults.buttonColors(containerColor = IncomeGreen)
                        ) {
                            Text(if (uiState.editingId == null) "Adicionar" else "Salvar")
                        }
                        if (uiState.editingId != null) {
                            OutlinedButton(
                                onClick  = { onEvent(GanhosEvent.CancelEdit) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Cancelar")
                            }
                        }
                    }
                }
            }
        }

        // ── Mensagem de erro ─────────────────────────────────────────────────
        item {
            AnimatedVisibility(
                visible = uiState.errorMessage != null,
                enter   = fadeIn() + expandVertically(),
                exit    = fadeOut() + shrinkVertically()
            ) {
                Card(
                    modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape     = RoundedCornerShape(12.dp),
                    colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.ErrorOutline, contentDescription = null, tint = MaterialTheme.colorScheme.onErrorContainer)
                        Text(text = uiState.errorMessage.orEmpty(), color = MaterialTheme.colorScheme.onErrorContainer, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        // ── Mensagem de sucesso ───────────────────────────────────────────────
        item {
            AnimatedVisibility(
                visible = uiState.successMessage != null,
                enter   = fadeIn() + expandVertically(),
                exit    = fadeOut() + shrinkVertically()
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape    = RoundedCornerShape(12.dp),
                    colors   = CardDefaults.cardColors(containerColor = IncomeGreenSurface)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = IncomeGreen)
                        Text(text = uiState.successMessage.orEmpty(), color = IncomeGreen, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        // ── Grafico anual ────────────────────────────────────────────────────
        item {
            Card(
                modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                shape     = RoundedCornerShape(16.dp),
                colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .height(18.dp)
                                    .background(IncomeGreen, RoundedCornerShape(2.dp))
                            )
                            Text(
                                "Totais por mes",
                                style      = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        YearDropdown(
                            selectedYear  = chartYear,
                            availableYears = availableYears,
                            onYearSelected = { chartYear = it }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                    AnnualGainsChart(monthlyTotals = monthlyTotals)
                }
            }
        }

        // ── Cabecalho da lista ────────────────────────────────────────────────
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(18.dp)
                        .background(IncomeGreen, RoundedCornerShape(2.dp))
                )
                Text(
                    "Lancamentos (${uiState.ganhos.size})",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // ── Lista vazia ──────────────────────────────────────────────────────
        if (uiState.ganhos.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape    = RoundedCornerShape(16.dp),
                    colors   = CardDefaults.cardColors(containerColor = IncomeGreenSurface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 28.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = null,
                            tint     = IncomeGreen.copy(alpha = 0.4f),
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text      = "Nenhum ganho registrado ainda.",
                            style     = MaterialTheme.typography.bodyMedium,
                            color     = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text      = "Use o formulario acima para adicionar seu primeiro ganho.",
                            style     = MaterialTheme.typography.bodySmall,
                            color     = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(uiState.ganhos, key = { it.id }) { ganho ->
                Card(
                    modifier  = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .animateContentSize(),
                    shape     = RoundedCornerShape(12.dp),
                    colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                    ) {
                        // Barra lateral colorida
                        Box(
                            modifier = Modifier
                                .width(5.dp)
                                .fillMaxHeight()
                                .background(
                                    color = IncomeGreen,
                                    shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
                                )
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment     = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text       = ganho.description.ifBlank { "Sem descricao" },
                                    style      = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text       = formatCurrency(ganho.amount),
                                    style      = MaterialTheme.typography.bodyLarge,
                                    color      = IncomeGreen,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text  = formatMonthYear(ganho.month, ganho.year),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row {
                                IconButton(onClick = { onEvent(GanhosEvent.Edit(ganho.id)) }) {
                                    Icon(
                                        Icons.Filled.Edit,
                                        contentDescription = "Editar",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(onClick = { onEvent(GanhosEvent.Delete(ganho.id)) }) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = "Remover",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

// ── Dropdown de ano ──────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun YearDropdown(
    selectedYear: Int,
    availableYears: List<Int>,
    onYearSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value         = selectedYear.toString(),
            onValueChange = {},
            readOnly      = true,
            label         = { Text("Ano") },
            trailingIcon  = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier      = Modifier
                .width(120.dp)
                .menuAnchor(type = MenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            availableYears.forEach { year ->
                DropdownMenuItem(
                    text    = { Text(year.toString()) },
                    onClick = { onYearSelected(year); expanded = false }
                )
            }
        }
    }
}

// ── Grafico de barras 12 meses ────────────────────────────────────────────────
@Composable
private fun AnnualGainsChart(monthlyTotals: List<Double>) {
    val maxValue = monthlyTotals.maxOrNull()?.takeIf { it > 0.0 } ?: 1.0

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment     = Alignment.Bottom
    ) {
        monthlyTotals.forEachIndexed { index, total ->
            val ratio = (total / maxValue).toFloat().coerceIn(0f, 1f)
            val animatedRatio by animateFloatAsState(
                targetValue    = ratio,
                animationSpec  = tween(durationMillis = 700),
                label          = "bar-month-$index"
            )
            val barHeight = (16f + (100f * animatedRatio)).dp

            Column(
                modifier = Modifier.width(72.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                if (total > 0.0) {
                    Text(
                        text      = formatChartLabel(total),
                        style     = MaterialTheme.typography.labelSmall,
                        maxLines  = 1,
                        textAlign = TextAlign.Center,
                        color     = IncomeGreen
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 16.dp)
                        .height(barHeight)
                        .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                        .background(
                            color = if (total > 0.0) IncomeGreen
                                    else MaterialTheme.colorScheme.surfaceVariant
                        )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text       = MONTH_NAMES[index],
                    style      = MaterialTheme.typography.labelSmall,
                    color      = if (total > 0.0) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (total > 0.0) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}
