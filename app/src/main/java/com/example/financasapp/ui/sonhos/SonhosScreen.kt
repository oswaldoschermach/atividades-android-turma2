package com.example.financasapp.ui.sonhos

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.financasapp.ui.components.formatCurrency
import com.example.financasapp.ui.theme.DreamIndigo
import com.example.financasapp.ui.theme.DreamIndigoSoft
import com.example.financasapp.ui.theme.OnGradientMuted
import com.example.financasapp.ui.theme.OnGradientPrimary
import com.example.financasapp.ui.theme.OnGradientSecondary
import com.example.financasapp.ui.theme.SonhosBlueSurface
import com.example.financasapp.ui.theme.SonhosGradientEnd
import com.example.financasapp.ui.theme.SonhosGradientStart
import com.example.financasapp.viewmodel.DreamStatus
import com.example.financasapp.viewmodel.SonhosEvent
import com.example.financasapp.viewmodel.SonhosUiState
import java.util.Calendar

private val MONTH_NAMES = listOf("Jan","Fev","Mar","Abr","Mai","Jun","Jul","Ago","Set","Out","Nov","Dez")

@Composable
fun SonhosScreen(
    uiState: SonhosUiState,
    onEvent: (SonhosEvent) -> Unit
) {
    val calendar = Calendar.getInstance()
    var selectedMonth by remember { mutableStateOf(calendar.get(Calendar.MONTH) + 1) }
    var selectedYear  by remember { mutableStateOf(calendar.get(Calendar.YEAR)) }
    var showMonthMenu by remember { mutableStateOf(false) }
    var showYearMenu  by remember { mutableStateOf(false) }
    val yearOptions   = remember(selectedYear) { (2000..2100).toList().sortedDescending() }
    val listState     = rememberLazyListState()

    LazyColumn(
        state          = listState,
        modifier       = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // ── Banner com gradiente ─────────────────────────────────────────────
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(SonhosGradientStart, SonhosGradientEnd)))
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
                            imageVector = Icons.Filled.Savings,
                            contentDescription = null,
                            tint     = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text       = "Sonhos e Metas",
                            style      = MaterialTheme.typography.titleLarge,
                            color      = OnGradientPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text  = "Acompanhe seus objetivos financeiros",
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
                        text  = "Saldo disponivel:",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnGradientMuted
                    )
                    Text(
                        text       = formatCurrency(uiState.saldoAtual),
                        style      = MaterialTheme.typography.titleSmall,
                        color      = OnGradientSecondary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // ── Formulario ────────────────────────────────────────────────────────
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
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(20.dp)
                                .background(DreamIndigo, RoundedCornerShape(2.dp))
                        )
                        Text(
                            text       = "Novo sonho",
                            style      = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                    val fieldShape = RoundedCornerShape(12.dp)
                    OutlinedTextField(
                        value         = uiState.nomeInput,
                        onValueChange = { onEvent(SonhosEvent.OnNomeChange(it)) },
                        label         = { Text("Nome do sonho") },
                        placeholder   = { Text("Ex: Viagem, Casa, Carro") },
                        shape         = fieldShape,
                        singleLine    = true,
                        leadingIcon   = { Icon(Icons.AutoMirrored.Filled.TrendingUp, contentDescription = null) },
                        modifier      = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value         = uiState.valorObjetivoInput,
                        onValueChange = { onEvent(SonhosEvent.OnValorObjetivoChange(it)) },
                        label         = { Text("Valor objetivo") },
                        placeholder   = { Text("Ex: 50.000,00") },
                        shape         = fieldShape,
                        singleLine    = true,
                        leadingIcon   = { Icon(Icons.Filled.AttachMoney, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier      = Modifier.fillMaxWidth()
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value         = "%02d".format(selectedMonth),
                            onValueChange = {},
                            label         = { Text("Mes") },
                            shape         = fieldShape,
                            singleLine    = true,
                            readOnly      = true,
                            leadingIcon   = {
                                IconButton(onClick = { showMonthMenu = true }) {
                                    Icon(Icons.Filled.CalendarMonth, contentDescription = "Selecionar mes")
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        DropdownMenu(expanded = showMonthMenu, onDismissRequest = { showMonthMenu = false }) {
                            MONTH_NAMES.forEachIndexed { index, name ->
                                DropdownMenuItem(
                                    text    = { Text(name) },
                                    onClick = {
                                        selectedMonth = index + 1
                                        showMonthMenu = false
                                    }
                                )
                            }
                        }
                        OutlinedTextField(
                            value         = selectedYear.toString(),
                            onValueChange = {},
                            label         = { Text("Ano") },
                            shape         = fieldShape,
                            singleLine    = true,
                            readOnly      = true,
                            leadingIcon   = {
                                IconButton(onClick = { showYearMenu = true }) {
                                    Icon(Icons.Filled.CalendarMonth, contentDescription = "Selecionar ano")
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        DropdownMenu(expanded = showYearMenu, onDismissRequest = { showYearMenu = false }) {
                            yearOptions.forEach { year ->
                                DropdownMenuItem(
                                    text    = { Text(year.toString()) },
                                    onClick = {
                                        selectedYear = year
                                        showYearMenu = false
                                    }
                                )
                            }
                        }
                    }

                    Button(
                        onClick  = { onEvent(SonhosEvent.Save) },
                        modifier = Modifier.fillMaxWidth(),
                        colors   = ButtonDefaults.buttonColors(containerColor = DreamIndigo)
                    ) {
                        Icon(Icons.Filled.Savings, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Adicionar sonho")
                    }
                }
            }
        }

        // ── Mensagem de erro ──────────────────────────────────────────────────
        item {
            AnimatedVisibility(
                visible = uiState.errorMessage != null,
                enter   = fadeIn() + expandVertically(),
                exit    = fadeOut() + shrinkVertically()
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape    = RoundedCornerShape(12.dp),
                    colors   = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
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
                    colors   = CardDefaults.cardColors(containerColor = SonhosBlueSurface)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = DreamIndigo)
                        Text(text = uiState.successMessage.orEmpty(), color = DreamIndigo, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }

        // ── Cabecalho da lista ─────────────────────────────────────────────────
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
                        .background(DreamIndigo, RoundedCornerShape(2.dp))
                )
                Text(
                    "Sonhos Cadastrados (${uiState.sonhos.size})",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // ── Lista vazia ────────────────────────────────────────────────────────
        if (uiState.sonhos.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape    = RoundedCornerShape(16.dp),
                    colors   = CardDefaults.cardColors(containerColor = SonhosBlueSurface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 28.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Savings,
                            contentDescription = null,
                            tint     = DreamIndigo.copy(alpha = 0.4f),
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text      = "Nenhum sonho cadastrado ainda.",
                            style     = MaterialTheme.typography.bodyMedium,
                            color     = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text      = "Use o formulario acima para adicionar seu primeiro sonho financeiro.",
                            style     = MaterialTheme.typography.bodySmall,
                            color     = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(uiState.sonhos, key = { it.id }) { sonho ->
                Card(
                    modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    shape     = RoundedCornerShape(16.dp),
                    colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Cabecalho do card
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(DreamIndigo.copy(alpha = 0.12f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Savings,
                                        contentDescription = null,
                                        tint = DreamIndigo,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Text(
                                    text       = sonho.nome,
                                    style      = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                            IconButton(onClick = { onEvent(SonhosEvent.Delete(sonho.id)) }) {
                                Icon(
                                    Icons.Filled.Delete,
                                    contentDescription = "Remover sonho",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

                        // Valores
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text  = "Objetivo",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text       = formatCurrency(sonho.valorObjetivo),
                                    style      = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color      = DreamIndigo
                                )
                            }
                            Column(
                                horizontalAlignment = Alignment.End,
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text  = "Falta",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text       = formatCurrency((sonho.valorObjetivo - uiState.saldoAtual).coerceAtLeast(0.0)),
                                    style      = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color      = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        // Progresso
                        val animatedProgress by animateFloatAsState(
                            targetValue   = sonho.progresso,
                            animationSpec = tween(durationMillis = 600),
                            label         = "dream-progress"
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text  = "Progresso",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text       = "${(animatedProgress * 100).toInt()}%",
                                    style      = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color      = DreamIndigo
                                )
                            }
                            LinearProgressIndicator(
                                progress    = { animatedProgress },
                                modifier    = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                                color       = DreamIndigo,
                                trackColor  = DreamIndigo.copy(alpha = 0.15f),
                                strokeCap   = StrokeCap.Round
                            )
                        }

                        // Tempo estimado
                        val monthsRemaining = calculateMonthsRemaining(sonho.valorObjetivo, uiState.saldoAtual)
                        if (monthsRemaining > 0) {
                            Text(
                                text       = "Estimativa: $monthsRemaining mes(es) para atingir o objetivo",
                                style      = MaterialTheme.typography.bodySmall,
                                color      = DreamIndigoSoft,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        StatusChip(status = sonho.status)
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun StatusChip(status: DreamStatus) {
    val (label, icon, chipColor) = when (status) {
        DreamStatus.ATINGIVEL                -> Triple("Atingivel", Icons.Filled.CheckCircle, Color(0xFF027A48))
        DreamStatus.PARCIALMENTE_ATINGIVEL   -> Triple("Parcialmente atingivel", Icons.AutoMirrored.Filled.TrendingUp, Color(0xFF1D4ED8))
        DreamStatus.NAO_ATINGIVEL            -> Triple("Nao atingivel", Icons.Filled.ErrorOutline, Color(0xFFB42318))
    }
    FilterChip(
        selected  = true,
        onClick   = {},
        label     = { Text(label, style = MaterialTheme.typography.labelMedium) },
        leadingIcon = { Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp)) },
        colors    = FilterChipDefaults.filterChipColors(
            selectedContainerColor     = chipColor.copy(alpha = 0.12f),
            selectedLabelColor         = chipColor,
            selectedLeadingIconColor   = chipColor
        )
    )
}

private fun calculateMonthsRemaining(targetAmount: Double, currentBalance: Double): Int {
    if (currentBalance >= targetAmount) return 0
    val remaining   = targetAmount - currentBalance
    val monthlyRate = currentBalance.coerceAtLeast(1.0)
    return (remaining / monthlyRate).toInt() + 1
}

