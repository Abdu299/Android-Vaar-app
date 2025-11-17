package no.uio.ifi.in2000.team1.vrapp.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import no.uio.ifi.in2000.team1.vrapp.data.repository.QuizRepository
import no.uio.ifi.in2000.team1.vrapp.model.quiz.Quiz
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories


/**
 * ViewModel for managing the quizzes of a specific category.
 * It fetches quiz data related to a given category and exposes it for the UI to observe.
 */

class QuizCategoryVM(
    private val cat: Categories,
    private val repo: QuizRepository = QuizRepository()
) : ViewModel() {
    private val numberOfQuizzes = 3
    private val _quizList: MutableStateFlow<List<Quiz>> = MutableStateFlow(emptyList())
    var quizzesState: StateFlow<List<Quiz>> = _quizList

    // Loads the quizzes of the category
    private fun loadQuizzes() {
        viewModelScope.launch {
            val lst = repo.getQuizzesOfCategory(cat)
            _quizList.value = if (lst.size > 3) {
                lst.take(numberOfQuizzes)
            } else {
                lst
            }
        }
    }

    init {
        loadQuizzes()
    }
}

//Factory to pass arguments to the viewmodel
@Suppress("UNCHECKED_CAST")
class QuizCategoryVMFactory(category: Categories) : ViewModelProvider.Factory {
    private val cat = category
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuizCategoryVM(cat) as T
    }
}
