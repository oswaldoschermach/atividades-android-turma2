package com.example.financasapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.financasapp.ui.theme.BalanceGradientEnd
import com.example.financasapp.ui.theme.BalanceGradientStart
import com.example.financasapp.ui.theme.OnGradientMuted
import com.example.financasapp.ui.theme.OnGradientPrimary
import com.example.financasapp.ui.theme.OnGradientSecondary

@Composable
fun BalanceCard(
    title: String,
    value: Double,
    modifier: Modifier = Modifier
) {
    val gradientColors = if (value >= 0.0)
        listOf(BalanceGradientStart, BalanceGradientEnd)
    else
        listOf(androidx.compose.ui.graphics.Color(0xFF7F1D1D), androidx.compose.ui.graphics.Color(0xFF991B1B))

    val statusText  = if (value >= 0.0) "Saude financeira positiva" else "Atencao: saldo negativo"
    val statusColor = if (value >= 0.0) OnGradientSecondary else androidx.compose.ui.graphics.Color(0xFFFCA5A5)
    val statusIcon  = if (value >= 0.0) Icons.AutoMirrored.Filled.TrendingUp else Icons.AutoMirrored.Filled.TrendingDown

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(brush = Brush.linearGradient(colors = gradientColors))
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector  = Icons.Filled.AccountBalanceWallet,
                contentDescription = null,
                tint         = OnGradientSecondary,
                modifier     = Modifier.size(16.dp)
            )
            Text(
                text  = title,
                style = MaterialTheme.typography.titleSmall,
                color = OnGradientMuted
            )
        }

        Text(
            text       = formatCurrency(value),
            style      = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color      = OnGradientPrimary
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector  = statusIcon,
                contentDescription = null,
                tint         = statusColor,
                modifier     = Modifier.size(14.dp)
            )
            Text(
                text  = statusText,
                style = MaterialTheme.typography.bodySmall,
                color = statusColor
            )
        }
    }
}

