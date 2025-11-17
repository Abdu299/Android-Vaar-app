package no.uio.ifi.in2000.team1.vrapp.ui.quiz


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import no.uio.ifi.in2000.team1.vrapp.model.quiz.Quiz
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories

/**
 * Displays a dynamic quiz screen that presents questions from a selected category,
 * allows users to respond, and provides feedback based on their answers.
 *
 * @param category The specific category of the quiz.
 * @param quizCategoryVM ViewModel that manages the state and logic of fetching quiz data for the given category.
 * @param navController Navigation controller for handling navigation actions.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizCatScreenNew(
    category: Categories,
    quizCategoryVM: QuizCategoryVM = viewModel(factory = QuizCategoryVMFactory(category)),
    navController: NavController
) {

    val quizzesOfCategory by quizCategoryVM.quizzesState.collectAsState()
    val numberOfQuizzes = quizzesOfCategory.size


    val interactionSource = remember { mutableStateOf(MutableInteractionSource()) }
    val score = remember { mutableIntStateOf(0) }
    val uiState = remember { mutableStateOf(QuizCategoryScreenState.QUESTION) }
    val currentQuizIndex = remember { mutableIntStateOf(0) }
    val currentQuiz = quizzesOfCategory[currentQuizIndex.intValue]
    val answers = currentQuiz.answerAlternatives

    val answersHistory = remember { MutableList<Boolean?>(numberOfQuizzes) { null } }

    // Get the screen height and width and derive a relative dp and sp,
    val conf = LocalConfiguration.current
    val screenWidth = conf.screenWidthDp
    val screenHeight = conf.screenHeightDp
    val fontSize = (screenWidth / 230).sp
    val hRelDp = (screenHeight / 660).dp

    //The main Screen of the quiz
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Go back")
                    }
                },

                colors = TopAppBarColors(
                    containerColor = Color(0xffB0DBF8),
                    actionIconContentColor = Color(0xffFFFFEB),
                    scrolledContainerColor = Color.Transparent,
                    navigationIconContentColor = Color(0xffFFFFEB),
                    titleContentColor = Color.Transparent,
                ),
                modifier = Modifier.height(40.dp)
            )
        }
    ) { paddingValues ->
        Card(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xffB0DBF8))

            //.padding(paddingValues).background(Color(0xffB0DBF8)),
            ,

            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent,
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
                    text = "QUIZ!",
                    color = Color(0xff105C8E),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 15.dp, bottom = 5.dp)
                )

                Text(
                    text = category.tema,
                    style = MaterialTheme.typography.titleLarge,
                    // modifier = Modifier.weight(1f)
                    modifier = Modifier.padding(top = 1.dp, bottom = 50 * hRelDp)
                )
                ResultBar(
                    modifier = Modifier
                        .padding(PaddingValues(start = 22.dp, end = 22.dp, bottom = 6.dp))
                        .height(8.dp)
                        .fillMaxWidth(),
                    answersHistory
                )

                if (uiState.value == QuizCategoryScreenState.QUESTION) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 0.dp, end = 16.dp, start = 16.dp),
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xff105D8E),
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        )
                        {
                            Text(
                                text = currentQuiz.question, style = TextStyle(
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Normal,
                                    textAlign = TextAlign.Center,
                                    color = Color.White
                                ),
                                modifier = Modifier.padding(
                                    top = hRelDp * 30,
                                    bottom = hRelDp * 15
                                )
                            )

                            QuestionsPage(
                                answers,
                                currentQuiz,
                                score,
                                uiState,
                                interactionSource,
                                fontSize,
                                screenHeight,
                                answersHistory,
                                currentQuizIndex
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                        .fillMaxSize()
                ) {

                    when (uiState.value) {
                        QuizCategoryScreenState.QUIZDONE -> {
                            QuizDone(
                                score,
                                navController,
                                numberOfQuizzes,
                                fontSize,
                                hRelDp
                            )
                        }

                        QuizCategoryScreenState.RIGHTANSWER -> {
                            CorrectAnswer(
                                uiState,
                                currentQuiz,
                                numberOfQuizzes,
                                currentQuizIndex,
                                fontSize,
                                hRelDp
                            )
                        }

                        else -> {
                            WrongAns(
                                uiState,
                                currentQuiz,
                                numberOfQuizzes,
                                currentQuizIndex,
                                fontSize,
                                hRelDp
                            )
                        }
                    }
                }

            }
        }
    }
}

//Composable for the UI of the questions screen
@Composable
fun QuestionsPage(
    answers: List<String>,
    currentQuiz: Quiz,
    score: MutableState<Int>,
    uiState: MutableState<QuizCategoryScreenState>,
    interactionSource: MutableState<MutableInteractionSource>,
    fontSize: TextUnit,
    screenHeight: Int,
    answersHistory: MutableList<Boolean?>,
    currentQuizIndex: MutableState<Int>
) {

    val hRelDp = (screenHeight / 500).dp
    Column(
        modifier = Modifier
            .fillMaxSize()
        //.padding(16.dp),
        ,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .padding(horizontal = 10.dp, vertical = 17.dp)
                //.weight(10f)
                .fillMaxSize(),
        ) {
            items(answers) { i ->

                Card(
                    modifier = Modifier
                        .size(200 * hRelDp, 150 * hRelDp)
                        .wrapContentHeight()
                        .clickable (
                            onClickLabel = "trykk for å vlege alternativet",
                            indication = null,
                            onClick = {
                                if (i == currentQuiz.rightanswer) {
                                    score.value++
                                    answersHistory[currentQuizIndex.value] = true
                                    uiState.value = QuizCategoryScreenState.RIGHTANSWER
                                } else {
                                    answersHistory[currentQuizIndex.value] = false
                                    uiState.value = QuizCategoryScreenState.WRONGANSWER
                                }

                            },
                            interactionSource = interactionSource.value,
                        ),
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
                        Text(
                            text = i,
                            style =
                            TextStyle(
                                fontSize = fontSize * 20,
                                fontWeight = FontWeight.Normal,
                                textAlign = TextAlign.Center,
                                color = Color.Black
                            ),

                            )

                    }
                }
            }
        }
    }

}

//Composable for the UI displayed when the user has finished the quiz
@Composable
fun QuizDone(
    score: MutableState<Int>, navController: NavController,
    numberOfQuizzes: Int, fontSize: TextUnit, hRelDp: Dp
) {


    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        //-------------------------------------

        Card(

            modifier = Modifier
                .background(Color(0xffB0DBF8))
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 0.dp, end = 16.dp, start = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xff105C8E),
            )
        ) {
            LazyColumn(

                horizontalAlignment = Alignment.CenterHorizontally,

                ) {

                item {
                    Text(
                        text = "${score.value} / $numberOfQuizzes", style = TextStyle(
                            fontSize = fontSize * 50,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = Color.White
                        ), modifier = Modifier.padding(vertical = hRelDp * 40)
                    )
                }
                item {
                    Text(
                        text = if (score.value / numberOfQuizzes.toDouble() <= 0.40) {
                            "Obs! Dette var visst litt vanskelige spørsmål... Sjekk ut fun facts siden for å lære mer om været, og prøv deg på en ny quiz igjen når du er klar!"
                        } else if (0.40 < score.value / numberOfQuizzes.toDouble() && score.value / numberOfQuizzes.toDouble() <= 0.70) {
                            "Nesten full pott! \n" +
                                    "Sjekk ut fun facts siden for å lære mer om været, og prøv deg på en ny quiz igjen når du er klar!"
                        } else {
                            "Wow! Du er en vær-ekspert!\n" +
                                    "Sjekk ut fun facts siden for å lære mer om været, og prøv deg på en ny quiz igjen når du er klar!"
                        },
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
                            textAlign = TextAlign.Center,
                            color = Color(0xffFFFFEB)
                        ), modifier = Modifier.padding(horizontal = 15.dp)
                    )

                }
            }

        }

        Button(
            onClick = {

                navController.navigate("FunFacts")
            },
            // interactionSource = interactionSource.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, end = 16.dp, start = 16.dp, bottom = 8.dp),
            shape = RoundedCornerShape(16)  // High value for rounded effect
            , colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
            Text(
                text = "Sjekk ut fun facts!",
                modifier = Modifier.padding(hRelDp * 15),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                )
            )
        }

        Button(
            onClick = {

                navController.navigate("Quiz")
            },
            // interactionSource = interactionSource.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp, end = 16.dp, start = 16.dp, bottom = 18.dp),
            shape = RoundedCornerShape(16)  // High value for rounded effect
            , colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
            Text(
                text = "Ta en ny quiz!",
                modifier = Modifier.padding(hRelDp * 15),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                )
            )
        }

    }

}

//Composable for the UI displayed when the user answers a question correctly
@Composable
fun CorrectAnswer(
    uiState: MutableState<QuizCategoryScreenState>,
    currentQuiz: Quiz,
    numberOfQuizzes: Int,
    currentQuizIndex: MutableState<Int>,
    fontSize: TextUnit,
    hRelDp: Dp
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 0.dp, end = 16.dp, start = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xff70C93A),
            )

        ) {
            Column(

                horizontalAlignment = Alignment.CenterHorizontally,

                ) {


                Text(
                    text = "Riktig!", style = TextStyle(
                        fontSize = fontSize * 50,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    ), modifier = Modifier.padding(vertical = hRelDp * 40)
                )
                Text(
                    text = currentQuiz.funfact.content,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center,
                        color = Color.Black
                    ), modifier = Modifier.padding(horizontal = 15.dp)
                )


            }

        }

        Button(
            onClick = {

                if (currentQuizIndex.value < numberOfQuizzes - 1) {
                    currentQuizIndex.value++
                    uiState.value = QuizCategoryScreenState.QUESTION
                } else {
                    uiState.value = QuizCategoryScreenState.QUIZDONE
                }
            },
            // interactionSource = interactionSource.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, end = 16.dp, start = 16.dp, bottom = 18.dp),
            shape = RoundedCornerShape(16)  // High value for rounded effect
            , colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
            Text(
                text = if (currentQuizIndex.value == numberOfQuizzes - 1) "Se Resultat" else "Neste Spørsmål",
                modifier = Modifier.padding(hRelDp * 15),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                )
            )
        }


    }
}

//Composable for the UI displayed when the user answers a question incorrectly
@Composable
fun WrongAns(
    uiState: MutableState<QuizCategoryScreenState>,
    currentQuiz: Quiz,
    numberOfQuizzes: Int,
    currentQuizIndex: MutableState<Int>,
    fontSize: TextUnit,
    hRelDp: Dp
) {


    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(top = 0.dp, end = 16.dp, start = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xffF36D6D),
            )

        ) {
            Column(

                horizontalAlignment = Alignment.CenterHorizontally,

                ) {


                Text(
                    text = "Dessverre!", style = TextStyle(
                        fontSize = fontSize * 50,
                        //70.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    ), modifier = Modifier.padding(vertical = hRelDp * 40)
                )
                Text(
                    text = currentQuiz.funfact.content,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center,
                        color = Color.Black
                    ), modifier = Modifier.padding(horizontal = 15.dp)
                )


            }

        }

        Button(
            onClick = {

                if (currentQuizIndex.value < numberOfQuizzes - 1) {
                    currentQuizIndex.value++
                    uiState.value = QuizCategoryScreenState.QUESTION
                } else {
                    uiState.value = QuizCategoryScreenState.QUIZDONE
                }
            },
            // interactionSource = interactionSource.value,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp, end = 16.dp, start = 16.dp, bottom = 18.dp),
            shape = RoundedCornerShape(16)  // High value for rounded effect
            , colors = ButtonDefaults.buttonColors(containerColor = Color.White)
        ) {
            Text(
                text = if (currentQuizIndex.value == numberOfQuizzes - 1) "Se Resultat" else "Neste Spørsmål",
                modifier = Modifier.padding(hRelDp * 15),
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Normal,
                    textAlign = TextAlign.Start,
                    color = Color.Black
                )
            )
        }


    }

}


//A composable for the progress bar of the quiz
@Preview
@Composable
fun ResultBar(
    modifier: Modifier = Modifier,
    answers: List<Boolean?> = listOf(null, null, null),
) {
    val horizontalPadding = 8.dp

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        answers.forEach { i ->
            Card(
                modifier = Modifier
                    .padding(horizontal = horizontalPadding)
                    .weight(1f)
                    .fillMaxSize(),
                colors = CardDefaults.cardColors(
                    containerColor = getResultColor(i)
                ),
                shape = RoundedCornerShape(10.dp)
            ) {}
        }

    }
}


// a helper function for the quiz progress bar
fun getResultColor(result: Boolean?): Color = when (result) {
    true -> Color(0xFF70C93A)
    false -> Color(0xFFF36D6D)
    null -> Color(0xFFA7A7A1)
}

