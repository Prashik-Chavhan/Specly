package com.pc.specly.ui.screens.homeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pc.specly.R
import com.pc.specly.ui.screens.homeScreen.component.DeviceInfo_Card
import com.pc.specly.ui.screens.homeScreen.component.DeviceStatistics
import com.pc.specly.ui.screens.homeScreen.component.LabelValue_Item
import com.pc.specly.ui.screens.homeScreen.component.StatisticsCard
import com.pc.specly.ui.theme.PaleSteelBlue
import com.pc.specly.ui.theme.PeriwinkleSky
import com.pc.specly.ui.theme.SoftMintGreen
import com.pc.specly.ui.theme.SpeclyTheme
import com.pc.specly.ui.theme.WarmSunbeamYellow

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {

    val dummyStatistics = listOf(
        DeviceStatistics(
            R.drawable.ic_usage,
            if (isSystemInDarkTheme()) Color(0xff526783) else PaleSteelBlue,
            "RAM usage",
            "7.4 GB",
            details = "of 12 GB used"
        ),
        DeviceStatistics(
            R.drawable.ic_storage,
            if (isSystemInDarkTheme()) Color(0xff315EAA) else PeriwinkleSky,
            "Storage",
            "128 GB",
            details = "92 GB available"
        ),
        DeviceStatistics(
            R.drawable.ic_battery,
            if (isSystemInDarkTheme()) Color(0xff3F7F55) else SoftMintGreen,
            "Battery",
            "78%",
            details = "18 hr estimated"
        ),
        DeviceStatistics(
            R.drawable.ic_hardware,
            if (isSystemInDarkTheme()) Color(0xff9A6800) else WarmSunbeamYellow,
            "CPU cores",
            "8",
            false,
            "3.2 GHz max clock"
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 175.dp),
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(Modifier.height(16.dp))
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            DeviceInfo_Card()
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(Modifier.height(8.dp))
            LabelValue_Item(
                "LIVE OVERVIEW",
                "Quick Statistics"
            )
        }
        items(dummyStatistics) { dummyStats ->
            StatisticsCard(
                deviceStatistics = dummyStats
            )
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Preview(name = "Phone Portrait", showBackground = true, device = Devices.PHONE)
@Preview(
    name = "Phone Landscape",
    showBackground = true,
    device = "spec:width=891dp,height=411dp,dpi=420"
)
@Composable
private fun HomeScreenPreview() {
    SpeclyTheme {
        HomeScreen()
    }
}
