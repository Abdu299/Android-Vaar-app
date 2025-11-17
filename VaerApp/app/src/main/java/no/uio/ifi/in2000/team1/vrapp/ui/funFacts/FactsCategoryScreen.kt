package no.uio.ifi.in2000.team1.vrapp.ui.funFacts


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories

/**
 * Composable function to display a screen with a list of fun facts categorized by specific topics,
 * using a ViewModel to fetch and manage the data.
 *
 * @param category The category of fun facts to display.
 * @param factsCategoryVM ViewModel that handles fetching and updating the list of facts based on the category.
 * @param navController Navigation controller to handle navigation actions within the app.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FactsCategoryScreen(
    category: Categories,
    factsCategoryVM: FactsCategoryVM = viewModel(factory = FactsCategoryVMFactory(category)),
    navController: NavController
) {

    val listState = rememberLazyListState()

    val factsOfCategory by factsCategoryVM.factsState.collectAsState()


    val categoryName = category.tema

    Scaffold(
        topBar = {
            TopAppBar(
                title = { /* You can put a title here if needed */ },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Go back")
                    }
                },
                colors = TopAppBarColors(
                    containerColor = Color(0xffB0DBF8),
                    actionIconContentColor = Color(0xffFFFFEB),
                    scrolledContainerColor = Color.White,
                    navigationIconContentColor = Color.White,
                    titleContentColor = Color.White,
                ),
            )
        }
    ) { paddingValues ->

        Card(
            modifier = Modifier.fillMaxSize(), colors = CardDefaults.cardColors(
                containerColor = Color(0xffB0DBF8),
            )
        ) {


            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {


                Text(
                    text = "Fun facts!",
                    color = Color(0xff105C8E),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp, bottom = 6.dp)
                )

                Text(
                    text = categoryName,
                    color = Color(0xff105C8E),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp, bottom = 6.dp)
                )


                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, end = 16.dp, start = 16.dp),
                    shape = RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 16.dp
                    )//, colors = Color(0xff105D8E)
                    , colors = CardDefaults.cardColors(
                        containerColor = Color(0xff105D8E),
                    )

                ) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()

                    ) {
                        item { Spacer(modifier = Modifier.height(10.dp)) }

                        items(factsOfCategory) { item -> Fact(item.content) }
                    }
                }
            }
        }
    }
}

/**
 * Displays a single fact in a styled card. This composable is designed to be reusable
 * and can handle any text passed to it, formatted to fit within a card.
 *
 * @param fact A string containing the fact to be displayed. A default text is provided for preview purposes.
 */
@Preview
@Composable
fun Fact(fact: String = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in") {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 20.dp)
            .wrapContentHeight(),

        shape = RoundedCornerShape(10.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xffFFFFEB),
        )
    ) {
        Column(
            modifier = Modifier
                .padding(vertical = 18.dp, horizontal = 30.dp)
        ) {
            Text(
                text = fact,
                modifier = Modifier.fillMaxWidth(),
                fontSize = 14.sp,
                textAlign = TextAlign.Start
            )
        }

    }
}