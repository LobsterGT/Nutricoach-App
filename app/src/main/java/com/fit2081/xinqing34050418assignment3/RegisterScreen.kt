package com.fit2081.xinqing34050418assignment3

import android.widget.Toast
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
import androidx.navigation.NavHostController
import com.fit2081.xinqing34050418assignment3.data.patients.PatientViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(modifier: Modifier = Modifier, navController: NavHostController, patientViewModel: PatientViewModel){
    val context = LocalContext.current
    // load patient data from viewmodel
    val patientId by patientViewModel.patientId.collectAsState()
    val patientName by patientViewModel.patientName.collectAsState()
    val phoneNumber by patientViewModel.phone.collectAsState()
    val password by patientViewModel.password.collectAsState()
    val confirmPassword by patientViewModel.confirmPassword.collectAsState()
    val patientIdError by patientViewModel.patientIdError.collectAsState()
    val patientNameError by patientViewModel.patientNameError.collectAsState()
    val invalidPhoneError by patientViewModel.invalidPhoneError.collectAsState()
    val registerPasswordError by patientViewModel.invalidPasswordError.collectAsState()
    val confirmPasswordError by patientViewModel.confirmPasswordError.collectAsState()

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
                text = "Register",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 20.sp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "My ID (Provided by your clinician)",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 12.sp),
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )

            //get user ID from csv then pass it in to DropDownUserID function to create drop down menu
            var expanded by remember { mutableStateOf(false) }
            val patientIdList by patientViewModel.allUnregisteredPatients.collectAsState(initial = emptyList())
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


                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        patientIdList.forEach { patient ->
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

                    // Error message
                    if (patientIdError) {
                        Text(
                            text = "Invalid User ID",
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Start,
                            fontSize = 10.sp,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "User Name",
                style = TextStyle(fontSize = 12.sp),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )
            OutlinedTextField(
                value = patientName,
                onValueChange = {
                    patientViewModel.setPatientName(it)
                    patientViewModel.setPatientNameError(false)
                },
                label = { Text("Enter Your Name") },
                //if isError is true, the UI provides a visual
                // indicator of a validation error state.
                isError = patientNameError,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (patientNameError) {
                Text(
                    text = "Your Username need to have at least 2 characters",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    fontSize = 10.sp,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .fillMaxWidth()
                )
            }

            // Add space between patientId and password
            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Phone number",
                style = TextStyle(fontSize = 12.sp),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = {
                    patientViewModel.setPhone(it)
                    patientViewModel.setInvalidPhoneError(false)
                },
                label = { Text("Enter Your Phone Number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                //if isError is true, the UI provides a visual
                // indicator of a validation error state.
                isError = invalidPhoneError,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // if phone error , display error message
            if (invalidPhoneError) {
                Text(
                    text = "Invalid Phone Number",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    fontSize = 10.sp,
                    modifier = Modifier.padding(top = 2.dp).fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Password",
                style = TextStyle(fontSize = 12.sp),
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
                isError = registerPasswordError,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (registerPasswordError) {
                Text(
                    text = "Invalid Password (password must contains at least 8 characters)",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    fontSize = 10.sp,
                    modifier = Modifier
                        .padding(top =2.dp)
                        .fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Confirm Password",
                style = TextStyle(fontSize = 12.sp),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start) // Ensures left alignment
            )
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = {
                    patientViewModel.setConfirmPassword(it)
                    patientViewModel.setInvalidConfirmPasswordError(false)
                },
                label = { Text("Enter Your Password Again") },
                isError = confirmPasswordError,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (confirmPasswordError) {
                Text(
                    text = "Password does not match",
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Start,
                    fontSize = 10.sp,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .fillMaxWidth()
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
                    //check if registration is valid
                    val canRegister = patientViewModel.validateRegistration()
                    if (canRegister) {
                        // If correct, show a toast message then login
                        Toast.makeText(context, "Register Successful", Toast.LENGTH_LONG).show()
                        //update patient data in database
                        CoroutineScope(Dispatchers.IO).launch{
                            patientViewModel.updatePatient()
                            patientViewModel.clearRegistrationFields()
                        }
                        navController.navigate("login")
                    } else {
                        // If incorrect, show an error toast message
                        Toast.makeText(context, "Invalid Detail", Toast.LENGTH_LONG).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Register")
            }

            Button(
                onClick = {
                    patientViewModel.clearRegistrationFields()
                    navController.navigate("login")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Login")
            }
        }
    }
}