package com.example.financasapp.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.financasapp.ui.components.BalanceCard
import com.example.financasapp.ui.components.formatCurrency
import com.example.financasapp.ui.theme.Blue40
import com.example.financasapp.ui.theme.ExpenseRed
import com.example.financasapp.ui.theme.HomeGradientEnd
import com.example.financasapp.ui.theme.HomeGradientStart
import com.example.financasapp.ui.theme.IncomeGreen
import com.example.financasapp.ui.theme.OnGradientMuted
import com.example.financasapp.ui.theme.OnGradientPrimary
import com.example.financasapp.viewmodel.HomeEvent
import com.example.financasapp.viewmodel.HomeUiState

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    onNavigateGanhos: () -> Unit,
    onNavigateGastos: () -> Unit,
    onNavigateSonhos: () -> Unit
) {
    var showContent by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { showContent = true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // ── Banner superior com gradiente ────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(HomeGradientStart, HomeGradientEnd)))
                .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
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
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Column {
                    Text(
                        text = "Financas App",
                        style = MaterialTheme.typography.headlineSmall,
                        color = OnGradientPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Controle financeiro pessoal",
                        style = MaterialTheme.typography.bodySmall,
                        color = OnGradientMuted
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showContent,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 4 })
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Saldo atual
                BalanceCard(title = "Saldo atual", value = uiState.saldoAtual)

                // Cards de estatistica
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Ganhos",
                        value = formatCurrency(uiState.totalGanhos),
                        accentColor = IncomeGreen,
                        icon = { Icon(Icons.AutoMirrored.Filled.TrendingUp, contentDescription = null, tint = IncomeGreen, modifier = Modifier.size(20.dp)) }
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "Gastos",
                        value = formatCurrency(uiState.totalGastos),
                        accentColor = ExpenseRed,
                        icon = { Icon(Icons.AutoMirrored.Filled.TrendingDown, contentDescription = null, tint = ExpenseRed, modifier = Modifier.size(20.dp)) }
                    )
                }

                StatCard(
                    modifier = Modifier.fillMaxWidth(),
                    title = "Sonhos ativos",
                    value = uiState.quantidadeSonhos.toString(),
                    accentColor = Blue40,
                    icon = { Icon(Icons.Filled.Savings, contentDescription = null, tint = Blue40, modifier = Modifier.size(20.dp)) }
                )

                GainsVsExpensesChart(
                    ganhos = uiState.totalGanhos,
                    gastos = uiState.totalGastos
                )

                // Botoes de navegacao rapida
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ElevatedButton(
                        onClick = onNavigateGanhos,
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = IncomeGreen,
                            contentColor   = Color.White
                        )
                    ) {
                        Icon(Icons.AutoMirrored.Filled.TrendingUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(text = "Ganhos", style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    ElevatedButton(
                        onClick = onNavigateGastos,
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = ExpenseRed,
                            contentColor   = Color.White
                        )
                    ) {
                        Icon(Icons.AutoMirrored.Filled.TrendingDown, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(text = "Gastos", style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    ElevatedButton(
                        onClick = onNavigateSonhos,
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = Blue40,
                            contentColor   = Color.White
                        )
                    ) {
                        Icon(Icons.Filled.Savings, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(text = "Sonhos", style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }

                ElevatedButton(
                    onClick = { onEvent(HomeEvent.Refresh) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.elevatedButtonColors()
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Atualizar dados")
                }
            }
        }
    }
}

// ── Grafico comparativo Ganhos x Gastos ──────────────────────────────────────
@Composable
private fun GainsVsExpensesChart(
    ganhos: Double,
    gastos: Double,
    modifier: Modifier = Modifier
) {
    val total        = (ganhos + gastos).coerceAtLeast(0.0)
    val ganhosWeight = if (total == 0.0) 0.5f else (ganhos / total).toFloat().coerceIn(0f, 1f).coerceAtLeast(0.01f)
    val gastosWeight = if (total == 0.0) 0.5f else (gastos / total).toFloat().coerceIn(0f, 1f).coerceAtLeast(0.01f)
    val media        = (ganhos + gastos) / 2.0

    Card(
        modifier = modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(16.dp),
        colors   = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Cabecalho da secao
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(18.dp)
                        .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(2.dp))
                )
                Text(
                    "Comparativo Ganhos x Gastos",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(IncomeGreen))
                        Text("Ganhos: ${formatCurrency(ganhos)}", color = IncomeGreen, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(ExpenseRed))
                        Text("Gastos: ${formatCurrency(gastos)}", color = ExpenseRed, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    }
                    Text(
                        "Media: ${formatCurrency(media)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Box(
                    modifier = Modifier.height(120.dp).width(52.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Box(modifier = Modifier.fillMaxWidth().weight(gastosWeight).background(ExpenseRed))
                        Spacer(modifier = Modifier.height(2.dp))
                        Box(modifier = Modifier.fillMaxWidth().weight(ganhosWeight).background(IncomeGreen))
                    }
                }
            }
        }
    }
}

// ── Card de estatistica ───────────────────────────────────────────────────────
@Composable
private fun StatCard(
    modifier: Modifier,
    title: String,
    value: String,
    accentColor: Color,
    icon: @Composable () -> Unit
) {
    Card(
        modifier  = modifier,
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(accentColor.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) { icon() }
                Text(
                    text  = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text       = value,
                style      = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color      = accentColor
            )
        }
    }
}

