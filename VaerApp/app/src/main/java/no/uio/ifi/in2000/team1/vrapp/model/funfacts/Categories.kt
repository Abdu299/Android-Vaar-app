package no.uio.ifi.in2000.team1.vrapp.model.funfacts


enum class Categories(val tema: String, val cat: Set<ChildCategory>) {
    NEDBOR("Nedbør", setOf(ChildCategory.REGN, ChildCategory.SNO)),
    LYN_OG_TORDEN("Lyn og torden", setOf(ChildCategory.LYN)),
    SKYER_OG_TAKE("Skyer og tåke", setOf(ChildCategory.VIND, ChildCategory.OVERSKYET)),
    SOL_OG_FINVAER("Sol og finvær", setOf(ChildCategory.SOL)),
    TEMPERATUR("Temperatur", setOf(ChildCategory.KALDT, ChildCategory.VARMT)),

    //SKYER("Overskyet",setOf(ChildCategorie.VIND,ChildCategorie.OVERSKYET) ),
    ALL("Blandet", emptySet())
}

enum class ChildCategory(val tema: String) {
    SOL("Sol"),
    OVERSKYET("Overskyet"),
    REGN("Regn"),
    SNO("Snø"),
    LYN("Lyn"),
    VIND("Vind"),
    KALDT("Kaldt"),
    VARMT("Varmt"),
    UNKNOWN("Unknown")
}

//TODO: fix non ascii letters