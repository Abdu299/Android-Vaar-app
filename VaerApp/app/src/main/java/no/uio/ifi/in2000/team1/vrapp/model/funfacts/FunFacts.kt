package no.uio.ifi.in2000.team1.vrapp.model.funfacts


data class FunFacts(
    val id: String,
    val cat: ChildCategory,
    val title: String,
    val content: String
)

fun findCat(tema: String): ChildCategory {
    return ChildCategory.entries.find { it.tema == tema } ?: return ChildCategory.UNKNOWN
}

fun findFatherCat(tema: ChildCategory): Categories {
    return Categories.entries.find { it.cat.contains(tema) } ?: return Categories.NEDBOR
}

