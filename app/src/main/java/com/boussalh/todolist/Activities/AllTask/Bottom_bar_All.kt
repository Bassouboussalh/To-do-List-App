package com.boussalh.todolist.Activities.AllTask

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.FabPosition
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun Bottom_bar_All(
    fabSize: Dp = 64.dp,               // diameter of floating button
    barHeight: Dp = 72.dp,             // height of the white rounded bar
    onFabClick: () -> Unit = {},
    onHomeClick: () -> Unit = {},
    onCalendarClick: () -> Unit = {},
    onDocsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // state to show selected icon visually (optional)
    var selected by remember { mutableStateOf("home") }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onFabClick,
                backgroundColor = Color(0xFF2196F3), // blue
                contentColor = Color.White,
                modifier = Modifier.size(fabSize)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        bottomBar = {
            // outer padding so the rounded bar isn't at screen edge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                // rounded white bar
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(30.dp),
                    elevation = 8.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(barHeight)
                ) {
                    // The Row contains: icon, icon, spacer for FAB, icon, icon
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Left two icons
                        IconButton(
                            onClick = { selected = "home"; onHomeClick() },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home",
                                tint = if (selected == "home") Color(0xFF2196F3) else Color.Gray
                            )
                        }

                        IconButton(
                            onClick = { selected = "calendar"; onCalendarClick() },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Calendar",
                                tint = if (selected == "calendar") Color(0xFF2196F3) else Color.Gray
                            )
                        }

                        // Center spacer to make room for the FAB (ensure width >= fab diameter)
                        Spacer(modifier = Modifier.width(fabSize))

                        // Right two icons
                        IconButton(
                            onClick = { selected = "docs"; onDocsClick() },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Description,
                                contentDescription = "Docs",
                                tint = if (selected == "docs") Color(0xFF2196F3) else Color.Gray
                            )
                        }

                        IconButton(
                            onClick = { selected = "settings"; onSettingsClick() },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = if (selected == "settings") Color(0xFF2196F3) else Color.Gray
                            )
                        }
                    }
                }
            }
        }
    ) {}
}

@Preview
@Composable
fun BottomBarWithCenteredFabPreview() {
    Bottom_bar_All()
}