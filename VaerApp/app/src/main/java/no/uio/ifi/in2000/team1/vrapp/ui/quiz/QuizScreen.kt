package no.uio.ifi.in2000.team1.vrapp.ui.quiz


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.DynamicDrawableImage
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories

/**
 * Displays a quiz category selection screen where users can choose from various weather-related
 * topics to test their knowledge. Each category is represented by a card that, when clicked,
 * navigates to a specific quiz for that category.
 *
 * @param navController Navigation controller to manage navigation actions within the app.
 */
@Composable
fun QuizCategoryScreen(navController: NavController) {


    val categories = Categories.entries


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xffB0DBF8))
    ) {


        Column(
            modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // FunFactsCard(40.dp, animateContent = false)
            Text(
                text = "QUIZ!",
                color = Color(0xff105C8E),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 40.dp, bottom = 15.dp)
            )


            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, end = 16.dp, start = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xff105D8E),
                ),
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {


                    Text(
                        text = "Ta en kjapp quiz for å teste dine vær-kunnskaper! Hvilke tema ønsker du å testes i?",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xffFFFFEB),
                        //fontSize = 17.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center


                    )

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(15.dp),
                        horizontalArrangement = Arrangement.spacedBy(15.dp),
                        modifier = Modifier
                            .padding(horizontal = 1.dp, vertical = 5.dp)
                            //.weight(10f)
                            .fillMaxSize(),
                        //contentPadding = PaddingValues(top = 10.dp, bottom = 30.dp),

                    )
                    {

                        items(categories) { category ->
                            val iconResource = when (category) {
                                Categories.NEDBOR -> "heavysleet"
                                Categories.LYN_OG_TORDEN -> "heavyrainandthunder"
                                Categories.SKYER_OG_TAKE -> "cloudy"
                                Categories.SOL_OG_FINVAER -> "clearsky_day"
                                Categories.TEMPERATUR -> "temperature101"

                                else -> "sleetshowersandthunder_day"

                            }



                            CategoryCardQuiz(
                                category,
                                iconResource,
                                onClick = { navController.navigate("QuizScreen/$category") })
                        }

                    }
                }
            }
        }
    }
}

/**
 * A reusable card component for displaying quiz categories. Each card displays an icon and the name of the category,
 * and it can be tapped to navigate to a specific quiz.
 *
 * @param category The category data object containing details like name to be displayed.
 * @param iconResource A string representing the resource identifier for the icon associated with the category.
 * @param onClick A lambda function that is executed when the card is clicked, used for navigation.
 */
@Composable
fun CategoryCardQuiz(
    category: Categories,
    iconResource: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            //.padding(vertical = 5.dp)
            .clickable(onClickLabel = "trykk for å velge kategorien",onClick = onClick)
            .height(150.dp)
            .wrapContentHeight(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xffFFFFEB),
        )
    ) {

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(10.dp)
                .fillMaxSize()
        ) {
            DynamicDrawableImage(iconResource)

            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = category.tema,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                ),
                //modifier = Modifier.weight(1f)
            )
        }
    }
}

enum class QuizCategoryScreenState {
    QUESTION,
    WRONGANSWER,
    RIGHTANSWER,
    QUIZDONE
}