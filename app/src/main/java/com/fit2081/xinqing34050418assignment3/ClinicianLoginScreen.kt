package com.fit2081.xinqing34050418assignment3

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.fit2081.xinqing34050418assignment3.data.patients.ClinicianLoginViewModel

@Composable
fun ClinicianLoginScreen(modifier: Modifier = Modifier, navController: NavHostController, clinicianLoginViewModel: ClinicianLoginViewModel) {
    val context = LocalContext.current

    val clinicianKey by clinicianLoginViewModel.clinicianKey.collectAsState()
    val clinicianKeyError by clinicianLoginViewModel.clinicianKeyError.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Clinician Login",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = clinicianKey,
            onValueChange = {
                clinicianLoginViewModel.setClinicianKey(it)
                clinicianLoginViewModel.setClinicianKeyError(false)
            },
            label = { Text("Enter Your Clinician Key") },
            isError = clinicianKeyError,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (clinicianKeyError) {
            Text(
                text = "Invalid Key",
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(top = 2.dp).fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if(clinicianLoginViewModel.checkClinicianKey()){
                    clinicianLoginViewModel.clearClinicianKey()
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                    navController.navigate("ClinicianDashboard")
                }else{
                    Toast.makeText(context, "Invalid Key", Toast.LENGTH_LONG).show()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6E0DD6)
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Login logo",
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(4.dp)) // Space between icon and text
            Text("Clinician Login")
        }
    }
}
