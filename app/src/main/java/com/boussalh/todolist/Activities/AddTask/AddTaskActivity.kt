package com.boussalh.todolist.Activities.AddTask

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerLayoutType
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.boussalh.todolist.Domain.model.Reminder
import com.boussalh.todolist.R
import com.boussalh.todolist.presentation.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview
@Composable
fun AddTaskScreen(
    onCancelClick: () -> Unit = {},
    onFabClick: (String, String) -> Unit = { _, _ -> }
) {
    var showCalendar by remember { mutableStateOf(false) }

    var selectedDateText by remember {
        mutableStateOf("Set due date")
    }

    val datePickerState = rememberDatePickerState()

    val timeState = rememberTimePickerState(
        is24Hour = true
    )
    var timeSelected by remember { mutableStateOf("set Time") }

    var showDialog by remember { mutableStateOf(false) }

    val viewModel : MainViewModel = hiltViewModel()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (showDialog) {
            Dialog(
                onDismissRequest = { showDialog = false },
                properties = DialogProperties(usePlatformDefaultWidth = true)
            ) {
                ElevatedCard(
                    modifier = Modifier
                        .background(color = androidx.compose.material3.MaterialTheme.colorScheme.surface,
                            shape = androidx.compose.material3.MaterialTheme.shapes.extraLarge),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                    ) {

                        Text(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            text = "Select time"
                        )

                        TimePicker(
                            state = timeState,
                            layoutType = TimePickerLayoutType.Vertical,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {

                            Button(
                                modifier = Modifier.padding(end = 8.dp),
                                onClick = { showDialog = false }
                            ) {
                                Text(
                                    text = "Cancel",
                                )
                            }

                            Button(
                                modifier = Modifier.padding(start = 8.dp),
                                onClick = {
                                    timeSelected = formattedTime(timeState.hour, timeState.minute)
                                    showDialog = false
                                }
                            ) {
                                Text(text = "OK")
                            }
                        }
                    }
                }
            }
        }
        if (showCalendar) {
            DatePickerDialog(
                onDismissRequest = { showCalendar = false },
                confirmButton = {
                    TextButton(onClick = {
                        showCalendar = false

                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val date = Instant.ofEpochMilli(millis)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()

                            selectedDateText = date.format(
                                DateTimeFormatter.ofPattern("dd MMM yyyy")
                            )
                        }
                    }) { Text("OK") }
                },
                dismissButton = {
                    TextButton(onClick = { showCalendar = false }) {
                        Text("Cancel")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(Modifier.height(35.dp))
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 19.dp),
        ) {
            val (addTask, cancel) = createRefs()
            Text(
                modifier = Modifier.constrainAs(addTask) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                },
                text = "Add Task",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2196F3)
            )
            TextButton(
                onClick = onCancelClick,
                modifier = Modifier.constrainAs(cancel) {
                    end.linkTo(parent.end)
                }
            ) {
                Text(
                    "Cancel",
                    fontSize = 14.sp,
                    color = Color(0xFFFF5722)
                )
            }
        }
        Spacer(Modifier.height(5.dp))

        var task by rememberSaveable { mutableStateOf("") }
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 19.dp),
            value = task,
            label = { Text("Task") },
            onValueChange = { task = it },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = colorResource(R.color.blue_grey)
            ),
        )

        Spacer(Modifier.height(21.dp))
        Text(
            "Category",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2196F3),
            modifier = Modifier.padding(start = 19.dp)
        )
        Spacer(Modifier.height(8.dp))
        Demo_ExposedDropdownMenuBox()
        Spacer(Modifier.height(8.dp))

        Text(
            "Date",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2196F3),
            modifier = Modifier.padding(start = 19.dp)
        )
        ConstraintLayout(modifier = Modifier.padding(start = 19.dp)) {
            val (dateIcon, dateTxt) = createRefs()
            IconButton(
                onClick = { showCalendar = true },
                modifier = Modifier.constrainAs(dateIcon) {
                    start.linkTo(parent.start)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = null,
                    tint = Color(0xFFFFC107)
                )
            }
            Text(
                text = selectedDateText,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.constrainAs(dateTxt) {
                    start.linkTo(dateIcon.end, margin = 8.dp)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                },
                textAlign = TextAlign.Center
            )
        }
        ConstraintLayout(modifier = Modifier.padding(start = 19.dp)) {
            val (dateIcon, dateTxt) = createRefs()
            IconButton(
                onClick = {showDialog = true},
                modifier = Modifier.constrainAs(dateIcon) {
                    start.linkTo(parent.start)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = null,
                    tint = Color(0xFFFF5722)
                )
            }
            Text(
                text = timeSelected,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.constrainAs(dateTxt) {
                    start.linkTo(dateIcon.end, margin = 8.dp)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                },
                textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(8.dp))

        Text(
            "Reminder",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2196F3),
            modifier = Modifier.padding(start = 19.dp)
        )
        ConstraintLayout(modifier = Modifier.padding(start = 19.dp)) {
            val (dateIcon, dateTxt) = createRefs()
            IconButton(
                onClick = {},
                modifier = Modifier.constrainAs(dateIcon) {
                    start.linkTo(parent.start)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.NotificationsNone,
                    contentDescription = null,
                    tint = Color(0xFFFF5722)
                )
            }
            Text(
                text = "Set Reminder",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.constrainAs(dateTxt) {
                    start.linkTo(dateIcon.end, margin = 8.dp)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                },
                textAlign = TextAlign.Center
            )
        }

        Spacer(Modifier.height(10.dp))
        Text(
            "Notes",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF2196F3),
            modifier = Modifier.padding(start = 19.dp)
        )
        Spacer(Modifier.height(10.dp))
        var notes by rememberSaveable { mutableStateOf("") }
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .height(162.dp)
                .padding(horizontal = 19.dp),
            value = notes,
            placeholder = { Text("Make sure to research from internet") },
            onValueChange = { notes = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = colorResource(R.color.blue_grey)
            ),
        )
        val context = LocalContext.current
        Bottom_bar(
            onFabClick = { onFabClick(task,selectedDateText) }
        )

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun Demo_ExposedDropdownMenuBox() {
    val context = LocalContext.current
    val category = arrayOf("Work", "Personal", "Shopping", "Health")
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf(category[0]) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 19.dp)
    ) {
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {
            OutlinedTextField(
                value = selectedText,
                onValueChange = {},
                readOnly = true,
                colors = TextFieldDefaults.textFieldColors(
                    backgroundColor = colorResource(R.color.blue_grey)
                ),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                category.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(text = item) },
                        onClick = {
                            selectedText = item
                            expanded = false
                            Toast.makeText(context, item, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

private fun formattedTime(hour: Int, minute: Int): String {
    val h = if (hour % 12 == 0) 12 else hour % 12
    val suffix = if (hour < 12) "AM" else "PM"
    return "%02d:%02d %s".format(h, minute, suffix)
}

fun toMillis(date: String, time: String): Long {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy hh:mm a")
    val localDateTime = LocalDateTime.parse("$date $time", formatter)
    return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
}

