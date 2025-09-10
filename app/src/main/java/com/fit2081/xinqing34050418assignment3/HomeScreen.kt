package com.fit2081.xinqing34050418assignment3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fit2081.xinqing34050418assignment3.data.AuthManager
import com.fit2081.xinqing34050418assignment3.data.patients.ClinicianDashboardViewModel
import com.fit2081.xinqing34050418assignment3.data.patients.ClinicianLoginViewModel
import com.fit2081.xinqing34050418assignment3.data.patients.HomeScreenViewModel
import com.fit2081.xinqing34050418assignment3.ui.theme.Assignment3Theme

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val loggedInPatientId = AuthManager.getUserId().toString()
            val homeScreenViewModel: HomeScreenViewModel = ViewModelProvider(
                this, HomeScreenViewModel.HomeScreenViewModelFactory(this@HomeActivity, loggedInPatientId)
            )[HomeScreenViewModel::class.java]
            val clinicianDashboardViewModel: ClinicianDashboardViewModel = ViewModelProvider(
                this, ClinicianDashboardViewModel.ClinicianDashboardViewModelFactory(this@HomeActivity)
            )[ClinicianDashboardViewModel::class.java]
            val clinicianLoginViewModel: ClinicianLoginViewModel = ViewModelProvider(
                this, ClinicianLoginViewModel.ClinicianLoginViewModelFactory(this@HomeActivity)
            )[ClinicianLoginViewModel::class.java]
            Assignment3Theme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = {MyBottomAppBar(navController, homeScreenViewModel, clinicianDashboardViewModel, clinicianLoginViewModel)}) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "Home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("Home") {
                            HomeScreen(
                                navController = navController,
                                homeScreenViewModel = homeScreenViewModel
                            )
                        }
                        composable("Insight") {
                            InsightScreen(
                                navController = navController,
                                homeScreenViewModel = homeScreenViewModel
                            )
                        }
                        composable("NutriCoach") {
                            NutriCoachScreen(
                                navController = navController,
                                homeScreenViewModel = homeScreenViewModel
                            )
                        }
                        composable("Settings") {
                            SettingScreen(
                                navController = navController,
                                homeScreenViewModel = homeScreenViewModel
                            )
                        }
                        composable("ClinicianLogin") {
                            ClinicianLoginScreen(
                                navController = navController,
                                clinicianLoginViewModel = clinicianLoginViewModel
                            )
                        }
                        composable("ClinicianDashboard") {
                            ClinicianDashboard(
                                navController = navController,
                                clinicianDashboardViewModel = clinicianDashboardViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavHostController, homeScreenViewModel: HomeScreenViewModel){
    val context = LocalContext.current
    val loggedInPatientId = AuthManager.getUserId().toString()
    val patientName by homeScreenViewModel.patientName.collectAsState()
    val totalScore by homeScreenViewModel.patientTotalScore.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Hello,",
                color = Color.Gray,
                fontWeight = FontWeight.Light,
                style = TextStyle(fontSize = 16.sp),
                modifier = Modifier.align(Alignment.Start).padding(8.dp).padding(top = 0.dp)
            )

            Text(
                text = patientName,
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 20.sp),
                modifier = Modifier.align(Alignment.Start).padding(8.dp).padding(top = 0.dp)
            )

            Row(
                modifier = Modifier
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = """
                            You've already filled in your Food Intake
                            Questionnaire, buy you can change details here:
                          """.trimIndent(),
                    style = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
                    modifier = Modifier.width(250.dp)
                )

                Spacer(modifier = Modifier.width(4.dp)) // Space between icon and text

                Button(
                    onClick = {
                        context.startActivity(Intent(context, Questionnaire::class.java))
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6E0DD6)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit, // Use an appropriate icon
                        contentDescription = "Edit",
                    )
                    Spacer(modifier = Modifier.width(4.dp)) // Space between icon and text
                    Text("Edit")
                }
            }

            Image(
                painter = painterResource(id = R.drawable.home_screen_pic),
                contentDescription = "Food Plate",
                modifier = Modifier.size(300.dp) // Adjust size as needed
            )

            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "My Score",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                    style = TextStyle(fontSize = 23.sp)
                )

                TextButton(
                    onClick = {
                        navController.navigate("Insight")
                        homeScreenViewModel.setSelectedItem(1)
                    }
                ) {
                    Text(
                        text = "See all scores",
                        fontWeight = FontWeight.Light,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowRight,
                        contentDescription = "Arrow",
                        tint = Color.Gray
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                // Upward Arrow
                Image(
                    painter = painterResource(id = R.drawable.arrow_up), // Replace with your clock image
                    contentDescription = "Clock Icon",
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                // Text Content
                Text(
                    text = "Your Food Quality score",
                    fontSize = 20.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(1f) // Pushes score to the right
                )

                // Score Text
                Text(
                    text = totalScore.toString() + "/100",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4CAF50) // Green color
                )
        }
            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = "What is the Food Quality Score?",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 20.sp),
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = """
                        Your Food Quality Score provides a snapshot of how well your 
                        eating patterns align with established food guidelines, helping
                        you identify both strengths and opportunities for improvement 
                        in your diet.

                        This personalized measurement considers various food groups 
                        including vegetables, fruits, whole grains, and proteins to give
                        you practical insights for making healthier food choices.
                       """.trimIndent(),
                style = TextStyle(fontSize = 12.sp, lineHeight = 16.sp),
                modifier = Modifier.align(Alignment.Start)
            )
        }
    }
}

// Composable function for creating the bottom navigation bar.
@Composable
fun MyBottomAppBar(navController: NavHostController, homeScreenViewModel: HomeScreenViewModel, clinicianDashboardViewModel: ClinicianDashboardViewModel, clinicianLoginViewModel: ClinicianLoginViewModel) {
    // State to track the currently selected item in the bottom navigation bar.
    val selectedItem by homeScreenViewModel.selectedItem.collectAsState()
    val context = LocalContext.current
    // List of navigation items: "home", "nutricoach", "settings".
    val items = listOf(
        "Home",
        "Insight",
        "NutriCoach",
        "Settings"
    )

    // NavigationBar composable to define the bottom navigation bar.
    NavigationBar {
        // Iterate through each item in the 'items' list along with its index.
        items.forEachIndexed { index, item ->
            // NavigationBarItem for each item in the list.
            NavigationBarItem(
                // Define the icon based on the item's name.
                icon = {
                    when (item) {
                        // If the item is "Home", show the Home icon.
                        "Home" -> Icon(Icons.Filled.Home, contentDescription = "Home")
                        "Insight" -> Icon(Icons.Default.Info, contentDescription = "Insight")
                        "NutriCoach" -> Icon(Icons.Filled.Person, contentDescription = "NutriCoach")
                        // If the item is "Settings", show the Settings icon.
                        "Settings" -> Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                },
                // Display the item's name as the label.
                label = { Text(item) },
                // Determine if this item is currently selected.
                selected = selectedItem == index,
                // Actions to perform when this item is clicked.
                onClick = {
                    if (selectedItem != index){
                        homeScreenViewModel.setSelectedItem(index)
                        homeScreenViewModel.clearNutriCoachFields()
                        clinicianLoginViewModel.clearClinicianKey()
                        clinicianDashboardViewModel.clearDashboard()
                    }
                    navController.navigate(items[index])
                }
            )
        }
    }
}



