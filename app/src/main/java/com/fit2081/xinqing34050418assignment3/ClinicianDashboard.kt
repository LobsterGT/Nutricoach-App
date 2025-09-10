package com.fit2081.xinqing34050418assignment3

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.fit2081.xinqing34050418assignment3.data.NutriCoachTips.UiState
import com.fit2081.xinqing34050418assignment3.data.patients.ClinicianDashboardViewModel


@Composable
fun ClinicianDashboard(modifier: Modifier = Modifier, navController: NavHostController, clinicianDashboardViewModel: ClinicianDashboardViewModel) {
    val context = LocalContext.current
    val averageMaleHeifaScore by clinicianDashboardViewModel.averageMaleHeifaScore.collectAsState()
    val averageFemaleHeifaScore by clinicianDashboardViewModel.averageFemaleHeifaScore.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = "Clinician Dashboard",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = Color.Gray,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
            ) {
                Text(
                    text = "Average HEIFA (Male)        :   ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
                Text(
                    text = averageMaleHeifaScore.toString(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                )
            }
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
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
            ) {
                Text(
                    text = "Average HEIFA (Female)     :   ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
                Text(
                    text = averageFemaleHeifaScore.toString(),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                )
            }
        }

        Divider(modifier = Modifier.padding(vertical = 24.dp))

        val placeholderPrompt = stringResource(R.string.data_pattern_placeholder)
        var prompt by rememberSaveable { mutableStateOf(placeholderPrompt) }
        val uiState by clinicianDashboardViewModel.uiState.collectAsState()
        val result by clinicianDashboardViewModel.dataPatern.collectAsState()

        Button(
            onClick = {
                clinicianDashboardViewModel.sendPrompt(prompt)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6E0DD6)
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Login logo",
                tint = Color.White
            )
            Text("Find Data Pattern")
        }

        Spacer(modifier = Modifier.height(8.dp))
        Box(modifier = Modifier.weight(1f)){
            if (uiState is UiState.Loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                if (uiState is UiState.Error) {
                    clinicianDashboardViewModel.setDataPattern(listOf((uiState as UiState.Error).errorMessage))
                } else if (uiState is UiState.SuccessList) {
                    val scrollState = rememberScrollState()
                    clinicianDashboardViewModel.setDataPattern((uiState as UiState.SuccessList).outputList)
                    LazyColumn {
                        items(result) { fact ->
                            Card(
                                modifier = Modifier
                                    .padding(8.dp)
                                    .fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Text(
                                    text = fact,
                                    modifier = Modifier.padding(16.dp),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ){
            Button(
                onClick = {
                    navController.navigate("Settings")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(0.3f)
            ) {
                Text("Done")
            }
        }
    }
}