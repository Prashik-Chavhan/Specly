package com.pc.specly.ui.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.specly.ui.theme.SpeclyTheme

private val UnselectedTabColor = Color(0xFF858B95)
private val TabItemSpacing = 4.dp
private val TabCornerRadius = 24.dp

@Composable
fun BottomBar(
    selectedRoute: BottomRoute,
    modifier: Modifier = Modifier,
    onItemClick: (BottomRoute) -> Unit = {}
) {
    val selectedIndex = bottomBarList
        .indexOfFirst { it.route == selectedRoute }
        .coerceAtLeast(0)
    val itemCount = bottomBarList.size
    val indicatorColor = MaterialTheme.colorScheme.onSurface
    val animatedIndex = animateFloatAsState(
        targetValue = selectedIndex.toFloat(),
        animationSpec = spring(
            dampingRatio = 0.82f,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "BottomBarIndicatorIndex"
    )

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.surface,
                    RoundedCornerShape(TabCornerRadius)
                )
                .padding(6.dp)
                .drawBehind {
                    if (itemCount == 0) return@drawBehind
                    val spacingPx = TabItemSpacing.toPx()
                    val itemWidth = (size.width - spacingPx * (itemCount - 1)) / itemCount
                    val rawOffsetX = animatedIndex.value * (itemWidth + spacingPx)
                    val offsetX = if (layoutDirection == LayoutDirection.Rtl) {
                        size.width - itemWidth - rawOffsetX
                    } else {
                        rawOffsetX
                    }
                    val cornerPx = minOf(TabCornerRadius.toPx(), size.height / 2f)
                    drawRoundRect(
                        color = indicatorColor,
                        topLeft = Offset(offsetX, 0f),
                        size = Size(itemWidth, size.height),
                        cornerRadius = CornerRadius(cornerPx, cornerPx)
                    )
                },
            horizontalArrangement = Arrangement.spacedBy(TabItemSpacing),
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomBarList.forEach { item ->
                val isSelected = selectedRoute == item.route
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) {
                        MaterialTheme.colorScheme.background
                    } else {
                        UnselectedTabColor
                    },
                    animationSpec = tween(
                        durationMillis = 240,
                        easing = FastOutSlowInEasing
                    ),
                    label = "BottomBarContentColor"
                )
                val iconScale = animateFloatAsState(
                    targetValue = if (isSelected) 1.08f else 1f,
                    animationSpec = spring(
                        dampingRatio = 0.65f,
                        stiffness = Spring.StiffnessMedium
                    ),
                    label = "BottomBarIconScale"
                )

                Surface(
                    selected = isSelected,
                    onClick = { onItemClick(item.route as BottomRoute) },
                    modifier = Modifier.weight(1f),
                    color = Color.Transparent,
                    shape = RoundedCornerShape(TabCornerRadius)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(item.icon),
                            contentDescription = item.label,
                            tint = contentColor,
                            modifier = Modifier
                                .size(20.dp)
                                .graphicsLayer {
                                    scaleX = iconScale.value
                                    scaleY = iconScale.value
                                }
                        )
                        Text(
                            text = item.label,
                            color = contentColor,
                            fontSize = 11.sp,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Bottom Bar Preview", showBackground = true, backgroundColor = 0xFF121212)
@Composable
private fun BottomBarPreview() {
    SpeclyTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            BottomBar(BottomRoute.Home)
        }
    }
}
