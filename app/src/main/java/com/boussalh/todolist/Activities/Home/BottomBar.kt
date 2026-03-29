package com.boussalh.todolist.Activities.Home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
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
fun BottomBarWithCenteredFab(
    fabSize: Dp = 64.dp,               // diameter of floating button
    barHeight: Dp = 80.dp, // height of the white rounded bar
    onFabClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    onHomeClick: () -> Unit = {},
    onCalendarClick: () -> Unit = {},
    onDocsClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    // state to show selected icon visually (optional)
    var selected by remember { mutableStateOf("home") }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight + fabSize / 2)   // space for FAB overlap
    ) {
        Surface(
            shape = RoundedCornerShape(40.dp),
            color = Color.White,
            elevation = 12.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(barHeight)
                .align(Alignment.BottomCenter)
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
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

        FloatingActionButton(
            onClick = onFabClick,
            backgroundColor = Color(0xFF2196F3),
            elevation = androidx.compose.material.FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp,
                pressedElevation = 10.dp
            ),
            modifier = Modifier
                .size(fabSize)
                .align(Alignment.TopCenter)
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
        }
    }
}

@Preview
@Composable
fun BottomBarWithCenteredFabPreview() {
    BottomBarWithCenteredFab()
}