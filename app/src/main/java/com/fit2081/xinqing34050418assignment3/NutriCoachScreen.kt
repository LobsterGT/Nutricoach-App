package com.fit2081.xinqing34050418assignment3

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.fit2081.xinqing34050418assignment3.data.patients.HomeScreenViewModel
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.UiState


@Composable
fun NutriCoachScreen(modifier: Modifier = Modifier, navController: NavHostController, homeScreenViewModel: HomeScreenViewModel) {
    val context = LocalContext.current
    val foundFruit by homeScreenViewModel.foundFruit.collectAsState()
    val fruitName by homeScreenViewModel.fruitName.collectAsState()
    val fruitFamily by homeScreenViewModel.fruitFamily.collectAsState()
    val fruitCalories by homeScreenViewModel.fruitCalories.collectAsState()
    val fruitFat by homeScreenViewModel.fruitFat.collectAsState()
    val fruitSugar by homeScreenViewModel.fruitSugar.collectAsState()
    val fruitCarbohydrates by homeScreenViewModel.fruitCarbohydrates.collectAsState()
    val fruitProtein by homeScreenViewModel.fruitProtein.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text("NutriCoach", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.align(Alignment.CenterHorizontally))

        Spacer(modifier = Modifier.height(8.dp))

        if(!homeScreenViewModel.checkOptimalFruitScore()){
            Text("Fruit Name", fontWeight = FontWeight.Bold)

            Row(modifier = Modifier.fillMaxWidth()){
                OutlinedTextField(
                    value = fruitName,
                    onValueChange = {homeScreenViewModel.setFruitName(it)},
                    label = { Text("Enter Fruit Name") },
                    shape = RoundedCornerShape(16.dp),
                    isError = !foundFruit,
                    modifier = Modifier
                        .weight(0.6f)
                        .height(64.dp)
                        .padding(end = 8.dp) // spacing between textfield and button
                )
                Button(
                    onClick = {
                        homeScreenViewModel.updateFruitDetail()
                    } ,
                    modifier = Modifier.weight(0.4f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
                ) {
                    Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Details", color = Color.White)
                }
            }
            // Error message
            if (!foundFruit) {
                Text(
                    text = "Fruit Not Found",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    fontSize = 8.sp,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "family      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "calories      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitCalories.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "fat      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitFat.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "sugar      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitSugar.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "carbohydrates      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitCarbohydrates.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.Gray,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = "protein      :  ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray
                    )
                    Text(
                        text = fruitProtein.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }

        }else{
            val imageUrl by homeScreenViewModel.imageUrl.collectAsState()
            //this image is inspired by ChatGPT
            AsyncImage(
                model = imageUrl,
                contentDescription = "Random Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        val placeholderPrompt = stringResource(R.string.prompt_placeholder)
        var prompt by rememberSaveable { mutableStateOf(placeholderPrompt) }
        val result by homeScreenViewModel.AIResult.collectAsState()
        val uiState by homeScreenViewModel.uiState.collectAsState()

        Button(
            onClick = {
                homeScreenViewModel.sendPrompt(prompt)
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
        ) {
            Icon(Icons.Default.Info, contentDescription = "AI Message", tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Motivational Message (AI)", color = Color.White)
        }

        Spacer(modifier = Modifier.height(8.dp))

            if (uiState is UiState.Loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                var textColor = MaterialTheme.colorScheme.onSurface
                if (uiState is UiState.Error) {
                    textColor = MaterialTheme.colorScheme.error
                    homeScreenViewModel.setAIResult((uiState as UiState.Error).errorMessage)
                } else if (uiState is UiState.Success) {
                    textColor = MaterialTheme.colorScheme.onSurface
                    homeScreenViewModel.setAIResult((uiState as UiState.Success).outputText)
                }
                val scrollState = rememberScrollState()
                Text(
                    text = result,
                    textAlign = TextAlign.Start,
                    color = textColor,
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(4.dp)
                        .verticalScroll(scrollState)
                )
            }

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Button(
                    onClick = {
                        homeScreenViewModel.setShowAiTips(true)

                        homeScreenViewModel.refreshTips()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE)),
                ) {
                    Text("Shows All Tips", color = Color.White)
                }
            }
        }
        val showAiTips by homeScreenViewModel.showAiTips.collectAsState()
        val allAiTips by homeScreenViewModel.allTips.collectAsState(initial = emptyList())
        if (showAiTips) {
            AlertDialog(
                // Switch the visibility of the dialog to false when the user dismisses it
                onDismissRequest = { homeScreenViewModel.setShowAiTips(false) },
                title = {},
                text = {
                    Column(
                        modifier = Modifier
                            .padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "AI Tips",
                            fontWeight = FontWeight.Bold,
                            style = TextStyle(fontSize = 24.sp)
                        )

                        LazyColumn(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            //iterate through the list
                            items(allAiTips) { tips ->
                                //display each tips in a card
                                Card(
                                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        tips.tips,
                                        fontSize = 16.sp,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {},
                dismissButton = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center // Centers the button horizontally
                    ) {
                        Button(
                            onClick = { homeScreenViewModel.setShowAiTips(false) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF6E0DD6)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Done")
                        }
                    }

                }
            )
        }
    }
