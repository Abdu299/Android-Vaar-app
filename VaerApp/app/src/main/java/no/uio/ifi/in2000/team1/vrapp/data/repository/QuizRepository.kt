package no.uio.ifi.in2000.team1.vrapp.data.repository

import no.uio.ifi.in2000.team1.vrapp.model.quiz.Quiz
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.utilities.GlobalStorageManager
import no.uio.ifi.in2000.team1.vrapp.utilities.LocalAppStorage

/**
 * Repository for quizzes stored in assets/Quizzes.txt
 * @param manager: takes in a localAppStorage object, leave as default
 * @property getQuizzes: returns a list of all quizzes
 * @property getQuizzesOfCategory: returns a list of quizzes which contain a funfact with given category
 */
class QuizRepository(manager: LocalAppStorage = GlobalStorageManager.manager) {
    private val assetManager = manager
    private val funfactsRepo = FunFactsRepository(manager)

    //Fetches all quizzes from the file Quizzes.txt
    private fun getQuizzes(): List<Quiz> {
        val str = assetManager.readAssetsString("Quizzes.txt")
        val retlist = mutableListOf<Quiz>()
        str.forEach { i ->
            val quiz = i.split(";")
            if (quiz.size == 7) {
                retlist.add(
                    Quiz(
                        quiz[0],
                        funfactsRepo.findFact(quiz[1]),
                        quiz[2], quiz[3], listOf(quiz[3], quiz[4], quiz[5], quiz[6]).shuffled()
                    )
                )
            }
        }
        return retlist.shuffled()
    }

    //Fetches all quizzes which contain a funfact with given category
    fun getQuizzesOfCategory(category: Categories): List<Quiz> {
        val children = category.cat
        val childrenStrings = mutableListOf<String>()
        for (i in children) {
            childrenStrings.add(i.tema)
        }
        if (category == Categories.ALL) {
            return getQuizzes()
        }
        return getQuizzes().filter { i -> childrenStrings.contains(i.funfact.cat.tema) }.shuffled()
    }
}
