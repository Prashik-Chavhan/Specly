package com.pc.specly.ui.screens.hardwareScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pc.specly.R
import com.pc.specly.ui.screens.hardwareScreen.component.HardwareHeroCard
import com.pc.specly.ui.screens.hardwareScreen.component.HardwareSpecItem
import com.pc.specly.ui.screens.hardwareScreen.component.HardwareSpecSection
import com.pc.specly.ui.screens.hardwareScreen.component.HardwareSpecSectionCard
import com.pc.specly.ui.theme.SpeclyTheme

private val sampleHardwareSections = listOf(
    HardwareSpecSection(
        title = "Device identity",
        items = listOf(
            HardwareSpecItem(label = "Manufacturer", value = "Google"),
            HardwareSpecItem(label = "Brand", value = "google"),
            HardwareSpecItem(label = "Model", value = "Pixel 8 Pro"),
            HardwareSpecItem(label = "Device codename", value = "husky"),
            HardwareSpecItem(label = "Hardware name", value = "husky")
        )
    ),
    HardwareSpecSection(
        title = "Processor",
        items = listOf(
            HardwareSpecItem(label = "CPU architecture", value = "ARM64"),
            HardwareSpecItem(label = "Supported ABIs", value = "arm64-v8a, armeabi-v7a"),
            HardwareSpecItem(label = "Processor cores", value = "8"),
            HardwareSpecItem(
                label = "CPU details",
                value = "Unavailable from current data source",
                isUnavailable = true
            )
        )
    )
)

@Composable
fun HardwareScreen(
    modifier: Modifier = Modifier,
    sections: List<HardwareSpecSection> = sampleHardwareSections,
) {
    HardwareScreenContent(
        sections = sections,
        onCopyClick = { },
        modifier = modifier
    )
}

@Composable
private fun HardwareScreenContent(
    sections: List<HardwareSpecSection>,
    onCopyClick: (HardwareSpecItem) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item(key = "hero_card") {
            HardwareHeroCard(
                eyebrow = "SYSTEM PROFILE",
                title = "Hardware",
                subtitle = "Core components and device capabilities",
                iconRes = R.drawable.ic_hardware
            )
        }

        items(
            items = sections,
            key = { section -> section.title }
        ) { section ->
            HardwareSpecSectionCard(
                section = section,
                onCopyClick = onCopyClick
            )
        }
    }
}

@Preview(name = "Hardware Light", showBackground = true, device = Devices.PHONE, heightDp = 960)
@Composable
private fun HardwareScreenLightPreview() {
    SpeclyTheme(darkTheme = false) {
        HardwareScreen()
    }
}

@Preview(name = "Hardware Dark", showBackground = true, device = Devices.PHONE, heightDp = 960)
@Composable
private fun HardwareScreenDarkPreview() {
    SpeclyTheme(darkTheme = true) {
        HardwareScreen()
    }
}
