package com.pc.specly.ui.screens.homeScreen.component

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class DeviceStatistics(
    val icon: Int,
    val tint: Color,
    val label: String,
    val value: String,
    val showProgressBar: Boolean = true,
    val details: String
)

@Composable
fun StatisticsCard(
    deviceStatistics: DeviceStatistics,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .height(165.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 3.dp
        ),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(deviceStatistics.tint.copy(0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(deviceStatistics.icon),
                    contentDescription = deviceStatistics.label,
                    tint = deviceStatistics.tint,
                    modifier = Modifier
                        .size(18.dp)
                )
            }
            Column {
                Text(
                    text = deviceStatistics.label,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 11.sp,
                        fontWeight = FontWeight(700),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
                Text(
                    text = deviceStatistics.value,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
            Column {
                if (deviceStatistics.showProgressBar) {
                    LinearProgressIndicator(
                        progress = { 0.3f }
                    )
                    Spacer(Modifier.height(4.dp))
                }
                Text(
                    text = deviceStatistics.details,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight(700)
                    ),
                    color = if (!isSystemInDarkTheme()) Color(0xFF7D8591) else Color(0xFF858B95)
                )
            }
        }
    }
}