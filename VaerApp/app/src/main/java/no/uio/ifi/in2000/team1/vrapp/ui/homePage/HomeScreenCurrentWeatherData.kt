package no.uio.ifi.in2000.team1.vrapp.ui.homePage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@Composable
fun HomeScreen_VaerDataNow(
    temp: Double = 0.0, precipitation: Double = 0.0,
    cloudCoverage: Double = 0.0, humidity: Double = 0.0, windSpeed: Double = 0.0
) {

    //changes color of the card based on temprature
    val tempratureColor =
        if (temp <= 0.0 && temp > -10.0) {
            Color(0xffb3edfb)
        } else if (temp <= -10.0) {
            Color(0xff00c3e9)
        } else if (temp <= 20.0 && temp > 10.0) {
            Color(0xfffff2df)
        } else if (temp > 20.0 && temp <= 25.0) {
            Color(0xffffcaba)
        } else if (temp > 25.0 && temp <= 30.0) {
            Color(0xffffa78d)
        } else if (temp > 30.0) {
            Color(0xffff623b)
        } else {
            Color(0xFFe0f7fa)
        }


    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .background(tempratureColor)
                .padding(16.dp)
        ) {
            Text(
                text = "%.1f°C".format(temp),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(8.dp))
            WeatherDataRow(label = "Nedbør", value = "$precipitation mm")
            WeatherDataRow(label = "Skydekk", value = "${cloudCoverage}%")
            WeatherDataRow(label = "Fuktighet", value = "${humidity}%")
            WeatherDataRow(label = "Vind Hastighet", value = "$windSpeed m/s")

        }
    }
}


//helper function to not rewrite same code multiple times
@Composable
fun WeatherDataRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            fontSize = 18.sp,
            textAlign = TextAlign.Start
        )
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            fontSize = 18.sp,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Medium
        )
    }
}