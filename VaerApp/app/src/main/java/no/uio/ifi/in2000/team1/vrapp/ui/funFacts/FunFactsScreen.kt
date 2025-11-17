package no.uio.ifi.in2000.team1.vrapp.ui.funFacts


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.DynamicDrawableImage

/**
 * Displays a screen featuring various fun facts about weather phenomena categorized by type.
 * Users can select a category to learn more about specific weather-related facts.
 *
 * @param navController Allows for navigation between composables based on user interactions.
 */
@Composable
fun FunFactsScreen(
    navController: NavController
) {

    val categories = Categories.entries

    val listState = rememberLazyListState()




    Card(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xffB0DBF8)),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent,
        )
    ) {


        Column(
            modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {

            // FunFactsCard(40.dp, animateContent = false)
            Text(
                text = "Fun facts!",
                color = Color(0xff105C8E),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 67.dp, bottom = 54.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 16.dp, start = 16.dp),
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xff105D8E),
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                ),


                ) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    // verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {


                    item {

                        Text(
                            text = "Lær mer om ulike værfenomener under!",
                            style = TextStyle(
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Normal,
                                textAlign = TextAlign.Center,
                                color = Color(0xffFFFFEB)
                            ),
                            modifier = Modifier.padding(vertical = 13.dp)

                        )

                    }




                    items(categories) { category ->

                        val iconResource = when (category) {
                            Categories.NEDBOR -> "heavysleet"
                            Categories.LYN_OG_TORDEN -> "heavyrainandthunder"
                            Categories.SKYER_OG_TAKE -> "cloudy"
                            Categories.SOL_OG_FINVAER -> "clearsky_day"
                            Categories.TEMPERATUR -> "temperature101"

                            else -> "sleetshowersandthunder_day"

                        }
                        if (category.tema != "Blandet") {

                            CategoryCard(
                                category,
                                iconResource,

                                onClick = { navController.navigate("CategoryScreen/$category") })
                        }
                    }

                }
            }

        }
    }
}

/**
 * Creates a clickable card for displaying a category item with an associated icon.
 *
 * @param category The category data object containing details like name.
 * @param iconResource A string representing the resource identifier for the icon associated with the category.
 * @param onClick A lambda function that is triggered when the card is clicked.
 */
@Composable
fun CategoryCard(
    category: Categories,
    iconResource: String,

    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable(onClickLabel = "trykk for å velge kategorien",onClick = onClick)
            .height(90.dp)//.background( Color),
        ,
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color((0xffFFFFEB)),
        )

    ) {


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            DynamicDrawableImage(iconResource)
            Spacer(modifier = Modifier.width(24.dp))
            Text(
                text = category.tema,
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

