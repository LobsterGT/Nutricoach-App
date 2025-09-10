package com.fit2081.xinqing34050418assignment3

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit2081.xinqing34050418assignment3.data.AuthManager
import com.fit2081.xinqing34050418assignment3.ui.theme.Assignment3Theme


class WelcomeScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WelcomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier){
    val context = LocalContext.current
//    context.deleteDatabase("item_database")
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(180.dp))
            // Add App name
            Text(
                text = "NutriTrack",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 40.sp)
            )

            // Add logo
            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.welcome_screen_logo),
                contentDescription = "Fit Logo",
                modifier = Modifier.size(120.dp) // Adjust size as needed
            )

            Spacer(modifier = Modifier.height(24.dp))

            // disclaimer text
            Text(
                text = """
                    This app provides general health and nutrition information
                    for educational purposes only. It is not intended as
                    medical advice, diagnosis, or treatment. Always consult a
                    qualified healthcare professional before making any
                    changes to your diet, exercise, or health regimen.
                    Use this app at your own risk.
                    If you’d like to an Accredited Practicing Dietitian (APD),
                    please visit the Monash Nutrition/Dietetics Clinic
                    (discounted rates for students):
                    https://www.monash.edu/medicine/scs/nutrition/clinics/nutrition
                    """.trimIndent(),
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Center, lineHeight = 18.sp),
            )

            // Add space between disclaimer and button
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    AuthManager.login(context)
                    if(AuthManager.getUserId() != null){
                        context.startActivity(Intent(context, HomeActivity::class.java))
                    }
                    else{
                        context.startActivity(Intent(context, LoginScreen::class.java))
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                modifier = Modifier.width(330.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Login")
            }

            Spacer(modifier = Modifier.height(60.dp))

            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "Designed By Chin Xin Qing (34050418)",
                style = TextStyle(fontSize = 12.sp, textAlign = TextAlign.Center)
            )
        }
    }
}
