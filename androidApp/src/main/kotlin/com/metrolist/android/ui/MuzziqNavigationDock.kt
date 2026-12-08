package com.metrolist.android.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.metrolist.shared.ui.navigation.AdaptiveNavigationItem
import com.metrolist.shared.ui.navigation.Screen

@Composable
internal fun MuzziqNavigationDock(
    items: List<AdaptiveNavigationItem<Screen>>,
    selectedScreen: Screen,
    onSelect: (Screen) -> Unit,
    itemModifier: (Screen) -> Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val tabShape = RoundedCornerShape(16.dp)
    val tabSpacing = 3.dp
    Box(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(start = 16.dp, end = 16.dp, bottom = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = colors.surfaceContainerLow,
            border = BorderStroke(1.dp, colors.onSurface.copy(alpha = 0.1f)),
            shadowElevation = 6.dp,
        ) {
            Box(Modifier.padding(5.dp)) {
                if (items.isNotEmpty()) {
                    BoxWithConstraints(Modifier.matchParentSize()) {
                        val tabWidth = (maxWidth - tabSpacing * (items.size - 1)) / items.size
                        val direction = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1 else 1
                        val selectedIndex = items.indexOfFirst { it.key == selectedScreen }.coerceAtLeast(0)
                        val position =
                            animateFloatAsState(
                                targetValue = selectedIndex.toFloat(),
                                animationSpec = tween(220, easing = CubicBezierEasing(0.77f, 0f, 0.175f, 1f)),
                                label = "dockSelection",
                            )
                        Box(
                            Modifier
                                .width(tabWidth)
                                .fillMaxHeight()
                                .graphicsLayer { translationX = (tabWidth + tabSpacing).toPx() * position.value * direction }
                                .clip(tabShape)
                                .background(Brush.horizontalGradient(listOf(colors.primaryContainer, colors.surfaceContainerLow)))
                                .border(1.dp, colors.secondary.copy(alpha = 0.24f), tabShape),
                        )
                    }
                }
                Row(
                    modifier = Modifier.selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(tabSpacing),
                ) {
                    items.forEach { item ->
                        key(item.key) {
                            val active = item.key == selectedScreen
                            val interaction = remember { MutableInteractionSource() }
                            val pressed by interaction.collectIsPressedAsState()
                            val iconScale = animateFloatAsState(if (pressed) 0.9f else 1f, tween(120), label = "dockPress")
                            val tint by animateColorAsState(
                                if (active) colors.secondary else colors.onSurfaceVariant,
                                tween(160),
                                label = "dockIconTint",
                            )
                            Column(
                                modifier =
                                    Modifier
                                        .weight(1f)
                                        .heightIn(min = 52.dp)
                                        .clip(tabShape)
                                        .then(itemModifier(item.key))
                                        .selectable(
                                            selected = active,
                                            role = Role.Tab,
                                            interactionSource = interaction,
                                            onClick = { onSelect(item.key) },
                                        ).padding(horizontal = 3.dp, vertical = 5.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(3.dp, Alignment.CenterVertically),
                            ) {
                                Icon(
                                    imageVector = if (active) item.selectedIcon else item.icon,
                                    contentDescription = null,
                                    modifier =
                                        Modifier.size(22.dp).graphicsLayer {
                                            scaleX = iconScale.value
                                            scaleY = iconScale.value
                                        },
                                    tint = tint,
                                )
                                Text(
                                    text = item.label,
                                    color = if (active) colors.onSurface else tint,
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
