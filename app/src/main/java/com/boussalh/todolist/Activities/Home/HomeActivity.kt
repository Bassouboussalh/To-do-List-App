package com.boussalh.todolist.Activities.Home

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.material.TextButton
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastForEachIndexed
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.boussalh.todolist.Activities.AddTask.Bottom_bar
import com.boussalh.todolist.Domain.model.CategoryModel
import com.boussalh.todolist.Domain.model.Reminder
import com.boussalh.todolist.R
import com.boussalh.todolist.presentation.MainViewModel
import com.boussalh.todolist.presentation.cancelAlarm
import dagger.hilt.android.AndroidEntryPoint


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    categories: SnapshotStateList<CategoryModel>,
    onFabClick: () -> Unit = {},
    allTaskClick:()-> Unit = {},
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.white))
            .padding(10.dp)
    ) {
        Spacer(Modifier.height(35.dp))
        var search by rememberSaveable { mutableStateOf("") }
        var categories: SnapshotStateList<CategoryModel> = categories
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 19.dp),
            value = search,
            label = { Text("Search for Tasks, Events") },
            onValueChange = { search = it },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = colorResource(R.color.blue_grey)
            ),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            }
        )
        Spacer(Modifier.height(24.dp))
        Text(
            text = "Categories",
            color = Color.Black,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(19.dp)
        )

        val rows = categories.chunked(3)
        val context = LocalContext.current
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            rows.forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.fastForEachIndexed { index, categoryModel ->
                        CategoryItem(
                            category = categoryModel,
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 8.dp),
                            onItemClick = {
                            }
                        )
                    }
                    if (row.size < 3) {
                        repeat(3 - row.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Today’s task",
                color = colorResource(R.color.black_grey),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(start = 19.dp)
                    .align(Alignment.CenterStart)
            )

            TextButton(
                onClick = allTaskClick,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 19.dp)
            ) {
                Text(
                    "See all",
                    fontSize = 14.sp,
                    color = colorResource(R.color.blue),
                )
            }
        }

        Scaffold(bottomBar = {
            BottomBarWithCenteredFab(
                onFabClick = onFabClick,
                modifier = Modifier.padding(top = 10.dp)
            )
        }) {
            if (uiState.data.isEmpty()) {
                Box(
                    modifier = Modifier
                        .padding(19.dp), contentAlignment = Alignment.Center
                ) {
                    Text(text = "Nothing found")
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .padding( bottom = 29.dp)
                ) {
                    items(uiState.data) {
                        Card(
                            modifier = Modifier
                                .padding(9.dp)
                                .height(55.dp)
                                .fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        color = colorResource(R.color.blue_grey),
                                        shape = RoundedCornerShape(10.dp)
                                    ),
                            ) {
                                var isSelected by rememberSaveable { mutableStateOf(false) }
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { isSelected = true },
                                    enabled = true,
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = colorResource(R.color.blue),
                                        unselectedColor = colorResource(R.color.blue)
                                    ),
                                    modifier = Modifier.align(Alignment.CenterStart)
                                )
                                Text(
                                    text = it.task,
                                    fontSize = 16.sp,
                                    color = colorResource(R.color.black),
                                    modifier = Modifier
                                        .padding(top = 18.dp, start = 45.dp)
                                )
                                Text(
                                    text = it.selectedDate,
                                    color = colorResource(R.color.blue),
                                    fontSize = 14.sp,
                                    modifier = Modifier
                                        .align(Alignment.CenterEnd)
                                        .padding(end = 20.dp)
                                )
                            }
                            if (it.isRepeat) {
                                IconButton(
                                    onClick = {
                                        cancelAlarm(context, it)
                                        viewModel.update(
                                            it.copy(
                                                isTaken = true,
                                                isRepeat = false
                                            )
                                        )
                                    }
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_personel),
                                        contentDescription = null
                                    )
                                }
                            }
                            IconButton(onClick = {
                                cancelAlarm(context, it)
                                viewModel.delete(it)
                            }) {
                                androidx.compose.material.Icon(
                                    painter = painterResource(id = R.drawable.ic_delete),
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }
            }
        }

    }
}


@Composable
fun CategoryItem(category: CategoryModel, modifier: Modifier = Modifier, onItemClick: () -> Unit) {
    Column(
        modifier = modifier
            .background(
                color = colorResource(R.color.white),
            )
            .size(100.dp)
            .border(
                width = 2.dp,
                brush = SolidColor(colorResource(R.color.blue)),
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onItemClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = category.ImagePath,
            contentDescription = null,
            modifier = Modifier
                .size(43.dp)
                .align(alignment = Alignment.CenterHorizontally)
                .padding(top = 20.dp),
        )
        Text(
            text = category.Name,
            color = category.Color,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(top = 8.dp)
                .align(Alignment.CenterHorizontally),
        )
    }
}






