package com.fit2081.xinqing34050418assignment3

import android.content.Intent
import android.content.Intent.ACTION_SEND
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.fit2081.xinqing34050418assignment3.data.patients.HomeScreenViewModel
import kotlin.math.roundToInt

@Composable
fun InsightScreen(modifier: Modifier = Modifier, navController: NavHostController, homeScreenViewModel: HomeScreenViewModel) {
    var context = LocalContext.current
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(bottom = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Insight: Food Score",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 30.sp)
            )

            Spacer(Modifier.height(20.dp))

            val vegetableScore by homeScreenViewModel.vegetableScore.collectAsState()
            val fruitScore by homeScreenViewModel.fruitScore.collectAsState()
            val grainsCerealsScore by homeScreenViewModel.grainsCerealsScore.collectAsState()
            val wholeGrainsScore by homeScreenViewModel.wholeGrainsScore.collectAsState()
            val meatAlternativesScore by homeScreenViewModel.meatAlternativesScore.collectAsState()
            val dairyScore by homeScreenViewModel.dairyScore.collectAsState()
            val waterScore by homeScreenViewModel.waterScore.collectAsState()
            val unsaturatedFatsScore by homeScreenViewModel.unsaturatedFatsScore.collectAsState()
            val sodiumScore by homeScreenViewModel.sodiumScore.collectAsState()
            val sugarScore by homeScreenViewModel.sugarScore.collectAsState()
            val alcoholScore by homeScreenViewModel.alcoholScore.collectAsState()
            val discretionaryFoodsScore by homeScreenViewModel.discretionaryFoodsScore.collectAsState()
            val saturatedFatsScore by homeScreenViewModel.saturatedFatsScore.collectAsState()
            val totalScore by homeScreenViewModel.patientTotalScore.collectAsState()

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Vegetables",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  vegetableScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${vegetableScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Fruits",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  fruitScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${fruitScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Grains & Cereals",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  grainsCerealsScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${grainsCerealsScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Whole Grains",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  wholeGrainsScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${wholeGrainsScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Meat & Alternatives",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  meatAlternativesScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${meatAlternativesScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Dairy",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  dairyScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${dairyScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Water",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  waterScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${waterScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Unsaturated Fats",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  unsaturatedFatsScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${unsaturatedFatsScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Sodium",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  sodiumScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${sodiumScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Sugar",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  sugarScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${sugarScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Alcohol",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  alcoholScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${alcoholScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }
            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Discretionary Foods",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  discretionaryFoodsScore.toFloat() / 10 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${discretionaryFoodsScore.toFloat().roundToInt()} / 10",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Saturated Fats",
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(fontSize = 16.sp),
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = {  saturatedFatsScore.toFloat() / 5 },
                    modifier = Modifier.width(200.dp).height(8.dp) .clip(RoundedCornerShape(50))
                )// convert to double then round

                Spacer(Modifier.width(8.dp))

                Text(text = "${saturatedFatsScore.toFloat().roundToInt()} / 5",
                    style = TextStyle(fontSize = 16.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(20.dp))
            Text(
                text = "Total Food Quality Score",
                fontWeight = FontWeight.Bold,
                style = TextStyle(fontSize = 24.sp),
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(12.dp)
                    .padding(top = 0.dp)
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                LinearProgressIndicator(
                    color = Color(0xFF6E0DD6),
                    progress = { totalScore.toFloat() / 100f },
                    modifier = Modifier.weight(1f).height(16.dp) .clip(RoundedCornerShape(50))
                )

                Spacer(Modifier.width(8.dp))
                Text(
                    text = "${totalScore.toFloat()} / 100",
                    style = TextStyle(fontSize = 12.sp),
                    modifier = Modifier.width(60.dp)
                )
            }

            Spacer(Modifier.height(16.dp))

            var shareText = "My total score of HEIFA is ${totalScore}"
            Button(
                onClick = {
                    //create a intent to share the text
                    val shareIntent = Intent(ACTION_SEND)
                    //set the type of data to share
                    shareIntent.type = "text/plain"
                    //set the data to share, in this case, the text
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareText)
                    //start the activity to share the text, with a chooser to select the app
                    context.startActivity(Intent.createChooser(shareIntent, "Share text via"))
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(250.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share",
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Share With Someone")
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate("NutriCoach")
                    homeScreenViewModel.setSelectedItem(2)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF6E0DD6)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(180.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star, // Use a rocket-related icon
                    contentDescription = "Improve Diet",
                    tint = Color.White
                )
                Text("Improve my diet")
            }
        }
    }
}