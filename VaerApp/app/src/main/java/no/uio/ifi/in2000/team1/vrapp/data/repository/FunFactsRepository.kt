package no.uio.ifi.in2000.team1.vrapp.data.repository


import no.uio.ifi.in2000.team1.vrapp.model.funfacts.FunFacts
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.findCat
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.ChildCategory
import no.uio.ifi.in2000.team1.vrapp.utilities.GlobalStorageManager
import no.uio.ifi.in2000.team1.vrapp.utilities.LocalAppStorage


/**
 * Repository for the fun facts are stored in assets/FunFacts.txt
 * Each fact is one line only, new line marks a new fact
 * @param manager: takes in a storage manager as an argument, leave as default
 * @property getFacts: returns a list of strings where each string is a fun fact
 * @property getFactsOfCategory: returns a list of facts with same category as the argument
 * @property findFact: returns the fact with the given id
 */
class FunFactsRepository(manager: LocalAppStorage = GlobalStorageManager.manager) {
    private val assetManager = manager

    //returns a list of strings where each string is a fun fact
    fun getFacts(): List<FunFacts> {
        val str = assetManager.readAssetsString("FunFacts.txt")
        val retlist = mutableListOf<FunFacts>()
        str.forEach { i ->
            retlist.add(
                FunFacts(
                    i.split(";")[0],
                    findCat(i.split(";")[1]),
                    i.split(";")[2],
                    i.split(";")[3]
                )
            )
        }
        return retlist
    }

    //returns a list of facts with same category as the argument
    fun getFactsOfCategory(category: Categories): List<FunFacts> {
        val children = category.cat
        val childrenStrings = mutableListOf<String>()
        for (i in children) {
            childrenStrings.add(i.tema)
        }
        return getFacts().filter { i -> childrenStrings.contains(i.cat.tema) }
    }

    fun findFact(factId: String): FunFacts {
        return getFacts().find { i -> i.id == factId } ?: FunFacts(
            "",
            ChildCategory.UNKNOWN,
            "",
            ""
        )
    }
}
