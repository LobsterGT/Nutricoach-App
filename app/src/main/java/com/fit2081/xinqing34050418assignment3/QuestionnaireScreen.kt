package com.fit2081.xinqing34050418assignment3

import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.fit2081.xinqing34050418assignment3.data.AuthManager
import com.fit2081.xinqing34050418assignment3.data.foodintakes.FoodIntakeViewModel
import com.fit2081.xinqing34050418assignment3.ui.theme.Assignment3Theme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar


class Questionnaire : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val loggedInPatientId = AuthManager.getUserId().toString()
            val foodIntakeViewModel: FoodIntakeViewModel = ViewModelProvider(
                this, FoodIntakeViewModel.FoodIntakeViewModelFactory(this@Questionnaire, loggedInPatientId)
            )[FoodIntakeViewModel::class.java]
            Assignment3Theme {
                Scaffold(
                    topBar = { MyTopBar()}
                ) { innerPadding ->
                    QuestionnaireScreen(modifier = Modifier.padding(innerPadding),foodIntakeViewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopBar(){
    val context = LocalContext.current
    CenterAlignedTopAppBar(
        title = {
            Text(
                "Food Intake Questionnaire",
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                // The Ellipsis property is used to truncate the text if it exceeds the available space.
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = {
                context.startActivity(Intent(context, LoginScreen::class.java))
            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Localized description"
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionnaireScreen(modifier: Modifier = Modifier, foodIntakeViewModel: FoodIntakeViewModel) {

    //load data from sharedPref
    val mContext = LocalContext.current
    val loggedInPatientId = AuthManager.getUserId().toString()
    val mealTime by foodIntakeViewModel.mealTime.collectAsState()
    val wakeTime by foodIntakeViewModel.wakeTime.collectAsState()
    val sleepTime by foodIntakeViewModel.sleepTime.collectAsState()
    val fruits by foodIntakeViewModel.fruits.collectAsState()
    val vegetables by foodIntakeViewModel.vegetables.collectAsState()
    val grains by foodIntakeViewModel.grains.collectAsState()
    val redMeat by foodIntakeViewModel.redMeat.collectAsState()
    val seafood by foodIntakeViewModel.seafood.collectAsState()
    val poultry by foodIntakeViewModel.poultry.collectAsState()
    val fish by foodIntakeViewModel.fish.collectAsState()
    val eggs by foodIntakeViewModel.eggs.collectAsState()
    val nutsSeeds by foodIntakeViewModel.nutsSeeds.collectAsState()
    val persona by foodIntakeViewModel.persona.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(top = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Tick all the food categories you can eat",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 16.sp),
                modifier = Modifier.align(Alignment.Start), // Ensures left alignment
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(3), // 3 columns
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(0.dp)
            ) {

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(checked = fruits, onCheckedChange = { foodIntakeViewModel.setFruits(it) })
                        Text(
                            text = "Fruits",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }


                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = vegetables,
                            onCheckedChange = { foodIntakeViewModel.setVegetables(it) })
                        Text(
                            text = "Vegetables",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = grains,
                            onCheckedChange = { foodIntakeViewModel.setGrains(it) })
                        Text(
                            text = "Grains",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = redMeat,
                            onCheckedChange = { foodIntakeViewModel.setRedMeat(it) })
                        Text(
                            text = "Red Meat",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = seafood,
                            onCheckedChange = { foodIntakeViewModel.setSeafood(it) })
                        Text(
                            text = "Seafood",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = poultry,
                            onCheckedChange = { foodIntakeViewModel.setPoultry(it) })
                        Text(
                            text = "Poultry",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = fish,
                            onCheckedChange = { foodIntakeViewModel.setFish(it) })
                        Text(
                            text = "Fish",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = eggs,
                            onCheckedChange = { foodIntakeViewModel.setEggs(it) })
                        Text(
                            text = "Eggs",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = nutsSeeds,
                            onCheckedChange = { foodIntakeViewModel.setNutsSeeds(it) })
                        Text(
                            text = "Nuts/Seeds",
                            style = TextStyle(fontSize = 12.sp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Your Persona",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start), // Ensures left alignment
                style = TextStyle(fontSize = 20.sp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = """
                     People can be broadly classified into 6 different types based on 
                     their eating preferences. Click on each button below to find out 
                     the different types, and select the type that best fits you!
                     """.trimIndent(),
                style = TextStyle(fontSize = 13.sp, lineHeight = 16.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            PersonaSection(foodIntakeViewModel = foodIntakeViewModel)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Which Persona Best Fit You?",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start), // Ensures left alignment
                style = TextStyle(fontSize = 16.sp)
            )

            val personas = listOf("Health Devotee", "Mindful Eater", "Wellness Striver", "Balance Seeker", "Health Procrastinator", "Food Carefree")
            var expanded by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = persona,
                    onValueChange = {},
                    trailingIcon = {
                        Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown Icon")
                    },
                    readOnly = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(Color.White), // White background
                    shape = RoundedCornerShape(8.dp)
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    personas.forEach { currentPersona ->
                        DropdownMenuItem(
                            text = { Text(currentPersona) },
                            modifier = Modifier.height(25.dp).fillMaxWidth(),
                            onClick = {
                                foodIntakeViewModel.setPersona(currentPersona)
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Timings",
                fontWeight = FontWeight.Bold,
            )

            // States to hold selected times
            val actionTime = listOf(mealTime, sleepTime, wakeTime)

            //store created timepicker
            val mTimePickerList =
                listOf(TimePickerFun(mealTime, timeSetter = { selectedTime -> foodIntakeViewModel.setMealTime(selectedTime)}),
                    TimePickerFun(sleepTime, timeSetter = { selectedTime -> foodIntakeViewModel.setSleepTime(selectedTime)}),
                    TimePickerFun(wakeTime, timeSetter = { selectedTime -> foodIntakeViewModel.setWakeTime(selectedTime)}))

            TimeSection(mTimePickerList, actionTime)

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center // Centers the button horizontally
            ) {
                Button(
                    onClick = {
                        //verified then save data
                        val errorMessage = foodIntakeViewModel.verifiedInput()
                        if(errorMessage == null){
                            // run a coroutiine to save food intake
                            CoroutineScope(Dispatchers.IO).launch {
                                foodIntakeViewModel.saveFoodIntake()
                            }
                            Toast.makeText(mContext, "Successfully Saved", Toast.LENGTH_LONG).show()
                            mContext.startActivity(Intent(mContext, HomeActivity::class.java))
                        }else{
                            Toast.makeText(mContext, errorMessage, Toast.LENGTH_LONG).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.width(150.dp)
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Composable
fun PersonaSection(modifier: Modifier = Modifier, foodIntakeViewModel: FoodIntakeViewModel){
    val healthDevotee by foodIntakeViewModel.healthDevotee.collectAsState()
    val mindfulEater by foodIntakeViewModel.mindfulEater.collectAsState()
    val wellnessStriver by foodIntakeViewModel.wellnessStriver.collectAsState()
    val balanceSeeker by foodIntakeViewModel.balanceSeeker.collectAsState()
    val healthProcrastinator by foodIntakeViewModel.healthProcrastinator.collectAsState()
    val foodCarefree by foodIntakeViewModel.foodCarefree.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(3), // 3 columns
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setHealthDevotee(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Health Devotee",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (healthDevotee) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setHealthDevotee(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_1),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Health Devotee",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I’m passionate about healthy eating & health plays a
                                        big part in my life. I use social media to follow active 
                                        lifestyle personalities or get new recipes/exercise
                                        ideas. I may even buy superfoods or follow a particular
                                        type of diet. I like to think I am super healthy.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setHealthDevotee(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setMindfulEater(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Mindful Eater",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (mindfulEater) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setMindfulEater(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_2),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Mindful Eater",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I’m health-conscious and being healthy and eating  
                                        healthy is important to me. Although health means
                                        different things to different people, I make conscious
                                        lifestyle decisions about eating based on what I
                                        believe healthy means. I look for new recipes and
                                        healthy eating information on social media.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setMindfulEater(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setWellnessStriver(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Wellness Striver",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (wellnessStriver) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setWellnessStriver(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_3),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Wellness Striver",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I aspire to be healthy (but struggle sometimes). 
                                        Healthy eating is hard work! I’ve tried to improve my 
                                        diet, but always find things that make it difficult to
                                        stick with the changes. Sometimes I notice recipe 
                                        ideas or healthy eating hacks, and if it seems easy
                                        enough, I’ll give it a go.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setWellnessStriver(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setBalanceSeeker(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Balance Seeker",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (balanceSeeker) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setBalanceSeeker(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_4),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Balance Seeker",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I try and live a balanced lifestyle, and I think that all 
                                        foods are okay in moderation. I shouldn’t have to feel
                                        guilty about eating a piece of cake now and again. I get
                                        all sorts of inspiration from social media like finding
                                        out about new restaurants, fun recipes and sometimes healthy eating tips.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setBalanceSeeker(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setHealthProcrastinator(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Health Procrastinator",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (healthProcrastinator) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setHealthProcrastinator(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_5),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Health Procrastinator",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I’m contemplating healthy eating but it’s not a priority 
                                        for me right now.I know the basics about what it
                                        means to be healthy, but it doesn’t seem relevant to
                                        me right now I have taken a few steps to be healthier
                                        but  Iam not motivated to make it a high priority
                                        because I  have too many other things going on in my life.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setHealthProcrastinator(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, // Align items vertically centered
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = {
                        foodIntakeViewModel.setFoodCarefree(true)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    modifier = Modifier.width(200.dp),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Food Carefree",
                        style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Start),
                    )
                }

                if (foodCarefree) {
                    AlertDialog(
                        modifier = Modifier.heightIn(max = 400.dp),
                        // Switch the visibility of the dialog to false when the user dismisses it
                        onDismissRequest = { foodIntakeViewModel.setFoodCarefree(false) },
                        title = {},
                        text = {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {

                                Image(
                                    painter = painterResource(id = R.drawable.persona_6),
                                    contentDescription = "Fit Logo",
                                    modifier = Modifier.size(90.dp) // Adjust size as needed
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Food Carefree",
                                    fontWeight = FontWeight.Bold,
                                    style = TextStyle(fontSize = 16.sp)
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text =
                                    """
                                        I’m not bothered about healthy eating. 
                                        I don’t really see the point and I don’t think about it. 
                                        I don’t really notice healthy eating tips or recipes and 
                                        I don’t care what I eat.
                                    """.trimIndent(),
                                    style = TextStyle(
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        lineHeight = 12.sp
                                    )
                                )
                            }
                        },
                        confirmButton = {},
                        dismissButton = {
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.Center // Centers the button horizontally
                            ) {
                                Button(
                                    onClick = { foodIntakeViewModel.setFoodCarefree(false)},
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF6E0DD6)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Dismiss")
                                }
                            }

                        }
                    )
                }
            }
        }
    }
    }

@Composable
fun TimePickerFun(mTime: String, timeSetter: (String) -> Unit): TimePickerDialog{
    val mContext = LocalContext.current
    //get current time
    val mCalendar = Calendar.getInstance()
    val mHour = mCalendar.get(Calendar.HOUR_OF_DAY)
    val mMinute = mCalendar.get(Calendar.MINUTE)
    mCalendar.time = Calendar.getInstance().time

    return TimePickerDialog(
        mContext,
        { _, mHour: Int, mMinute: Int ->
            val formatted = "%02d:%02d".format(mHour, mMinute)
            timeSetter(formatted)
        }, mHour, mMinute, false
    )
}

@Composable
fun TimeSection(mTimePickerList: List<TimePickerDialog>, actionTime: List<String>) {

    val questionList = listOf("What time of day approx. do you normally eat your biggest meal?",
        "What time of day approx. do you go to sleep at night?",
        "What time of day approx. do you wake up in the morning")

    mTimePickerList.forEachIndexed{index, item ->
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = questionList[index],
                    modifier = Modifier.width(250.dp),
                    style = TextStyle(fontSize = 16.sp)
                )
                OutlinedButton(
                    onClick = { item.show() },
                    modifier = Modifier
                        .width(150.dp)
                        .height(40.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.clock), // Replace with your clock image
                            contentDescription = "Clock Icon",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = actionTime[index], fontSize = 20.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

