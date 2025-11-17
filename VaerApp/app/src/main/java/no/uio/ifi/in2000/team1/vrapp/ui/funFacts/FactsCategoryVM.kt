package no.uio.ifi.in2000.team1.vrapp.ui.funFacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.FunFacts
import no.uio.ifi.in2000.team1.vrapp.data.repository.FunFactsRepository
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories

/**
 * ViewModel for managing fun facts associated with a specific category.
 * This ViewModel handles the fetching of fun facts from a repository based on the category,
 * and provides these facts to the UI via a state flow.
 */
class FactsCategoryVM(
    private val cat: Categories,
    private val funFactRepo: FunFactsRepository = FunFactsRepository()
) : ViewModel() {
    private val _factsList: MutableStateFlow<List<FunFacts>> = MutableStateFlow(emptyList())
    var factsState: StateFlow<List<FunFacts>> = _factsList


    private fun loadCategoryFacts() {
        viewModelScope.launch {
            _factsList.value = funFactRepo.getFactsOfCategory(cat)
        }
    }

    init {
        loadCategoryFacts()
    }
}


//VM factory to pass arguments to VM
@Suppress("UNCHECKED_CAST")
class FactsCategoryVMFactory(category: Categories) : ViewModelProvider.Factory {
    private val cat = category
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return FactsCategoryVM(cat) as T
    }
}