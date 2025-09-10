package com.fit2081.xinqing34050418assignment3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fit2081.xinqing34050418assignment3.data.AuthManager
import com.fit2081.xinqing34050418assignment3.data.patients.PatientViewModel
import com.fit2081.xinqing34050418assignment3.ui.theme.Assignment3Theme

class LoginScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val patientViewModel: PatientViewModel = ViewModelProvider(
                this, PatientViewModel.PatientViewModelFactory(this@LoginScreen)
            )[PatientViewModel::class.java]

            Assignment3Theme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "Login",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("Login") {
                            LoginScreen(navController = navController, patientViewModel = patientViewModel)
                        }
                        composable("Register") {
                            RegisterScreen(navController = navController, patientViewModel = patientViewModel)
                        }
                    }

                }
            }
        }
    }
}

/**
 * Composable function representing the login screen.
 * It includes fields for patientId and password, along with a login button.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(modifier: Modifier = Modifier, navController: NavHostController, patientViewModel: PatientViewModel) {
    val context = LocalContext.current

    // State to hold the username input. It's mutable and tied to the composable lifecycle.
    val patientId by patientViewModel.patientId.collectAsState()
    // State to hold the password input.
    val password by patientViewModel.password.collectAsState()
    val patientIdError by patientViewModel.patientIdError.collectAsState()
    val invalidPasswordError by patientViewModel.invalidPasswordError.collectAsState()
    // Surface acts as a container that fills the available space and applies a background color.
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Log in",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 32.sp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "My ID (Provided by your clinician)",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 20.sp),
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )

            //get user ID from csv then pass it in to DropDownUserID function to create drop down menu
            var expanded by remember { mutableStateOf(false) }

            val registeredPatientIdList by patientViewModel.allRegisteredPatients.collectAsState(initial = emptyList())
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = patientId,
                        onValueChange = {},
                        trailingIcon = {
                            Icon(
                                Icons.Default.ArrowDropDown,
                                contentDescription = "Dropdown Icon"
                            )
                        },
                        readOnly = true,
                        isError = patientIdError,
                        label = { Text("Please Select Your User ID") },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                            .background(Color.White), // White background
                        shape = RoundedCornerShape(8.dp)
                    )

                    // Error message
                    if (patientIdError) {
                        Text(
                            text = "Invalid User ID",
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Start,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .fillMaxWidth()
                        )
                    }

                        // Dropdown Menu
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            registeredPatientIdList.forEach { patient ->
                                val currentId = patient.patientId
                                DropdownMenuItem(
                                    text = { Text(currentId) },
                                    modifier = Modifier
                                        .height(25.dp)
                                        .fillMaxWidth(),
                                    onClick = {
                                        patientViewModel.setPatientId(currentId)
                                        expanded = false
                                        patientViewModel.setPatientIdError(false)
                                    }
                                )
                            }
                        }
                    }
                }

            // Add space between patientId and password
            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Password",
                style = TextStyle(fontSize = 20.sp),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )

            OutlinedTextField(
                value = password,
                onValueChange = {
                    patientViewModel.setPassword(it)
                    patientViewModel.setInvalidPasswordError(false)
                },
                label = { Text("Enter Your Password") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                //if isError is true, the UI provides a visual
                // indicator of a validation error state.
                isError = invalidPasswordError,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            // if phone error , display error message
            if (invalidPasswordError) {
                Text(
                    text = "Invalid Password",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.padding(top = 2.dp).fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "This app is only for pre-registered users.\nPlease Enter your ID and password or Register to claim your account on your first visit.",
                style = TextStyle(fontSize = 12.sp, lineHeight = 18.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    // Verify credentials against database
                    if (patientViewModel.checkPatientId() && patientViewModel.isAuthorized(patientId, password)) {
                        patientViewModel.setInvalidPasswordError(false)
                        AuthManager.login(patientId, context)
                        // If correct, show a toast message then login
                        Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                        patientViewModel.clearLoginFields()
                        context.startActivity(Intent(context, Questionnaire::class.java))
                    } else {
                        patientViewModel.setInvalidPasswordError(true)
                        patientViewModel.setPatientIdError(!patientViewModel.checkPatientId())
                        Toast.makeText(context, "Incorrect Credentials", Toast.LENGTH_LONG).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Continue")
            }

            // Student login button - navigates to the student login screen when clicked
            Button(
                onClick = {
                    patientViewModel.clearLoginFields()
                    navController.navigate("Register")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Register")
            }
        }
    }
}

