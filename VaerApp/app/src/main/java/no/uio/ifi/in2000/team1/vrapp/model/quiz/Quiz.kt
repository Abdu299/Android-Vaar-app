package no.uio.ifi.in2000.team1.vrapp.model.quiz

import no.uio.ifi.in2000.team1.vrapp.model.funfacts.FunFacts

// Quiz Class which contains quizz id, the funfact tied to the quiz, the question, the right answer and the answer alternatives which contain the right answer
data class Quiz(val quizId:String, val funfact: FunFacts,
                val question:String, val rightanswer:String,
                val answerAlternatives:List<String> )