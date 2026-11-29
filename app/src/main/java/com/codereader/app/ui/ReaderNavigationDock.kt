package com.codereader.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 一级导航只放常驻目的地，阅读和项目浏览仍由各自页面返回，避免主流程被导航项打断。 @author long */
internal enum class ReaderNavigationDestination(
    val title: String,
    val icon: ImageVector,
    val testTag: String,
) {
    HOME("首页", Icons.Outlined.Home, "navigation-home"),
    RECENT("最近", Icons.Outlined.History, "navigation-recent"),
    SETTINGS("设置", Icons.Outlined.Settings, "navigation-settings"),
}

@Composable
internal fun ReaderNavigationDock(
    selected: ReaderNavigationDestination,
    enabled: Boolean = true,
    onSelect: (ReaderNavigationDestination) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 288.dp)
                .fillMaxWidth()
                .testTag("navigation-dock"),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)),
            tonalElevation = 0.dp,
            shadowElevation = 10.dp,
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp)
                    .padding(4.dp),
            ) {
                val itemGap = 4.dp
                val itemWidth = (maxWidth - itemGap * (ReaderNavigationDestination.entries.size - 1)) /
                    ReaderNavigationDestination.entries.size
                val indicatorOffset by animateDpAsState(
                    targetValue = (itemWidth + itemGap) * selected.ordinal,
                    animationSpec = tween(durationMillis = 250),
                    label = "dock-selection-position",
                )
                // 选中胶囊沿轨道连续移动，保留当前位置到目标页的空间方向感。 @author long
                Surface(
                    modifier = Modifier
                        .offset(x = indicatorOffset)
                        .widthIn(min = itemWidth, max = itemWidth)
                        .fillMaxHeight(),
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {}
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(itemGap),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ReaderNavigationDestination.entries.forEach { destination ->
                        val active = destination == selected
                        val foreground by animateColorAsState(
                            targetValue = if (active) MaterialTheme.colorScheme.onPrimaryContainer
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            animationSpec = tween(durationMillis = 180),
                            label = "dock-content-${destination.name}",
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .selectable(
                                    selected = active,
                                    enabled = enabled,
                                    role = Role.Tab,
                                    onClick = { onSelect(destination) },
                                )
                                .testTag(destination.testTag),
                            contentAlignment = Alignment.Center,
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                            ) {
                                Icon(
                                    destination.icon,
                                    contentDescription = null,
                                    tint = foreground,
                                    modifier = Modifier.size(22.dp),
                                )
                                Text(
                                    text = destination.title,
                                    fontSize = 10.sp,
                                    lineHeight = 14.sp,
                                    color = foreground,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
