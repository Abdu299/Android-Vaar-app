package no.uio.ifi.in2000.team1.vrapp.repoTests

import io.mockk.every
import io.mockk.mockk
import no.uio.ifi.in2000.team1.vrapp.data.repository.FunFactsRepository
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.utilities.LocalAppStorage
import org.junit.Before
import org.junit.Test

class FunFactRepoTests {
    private lateinit var manager: LocalAppStorage
    private lateinit var repo: FunFactsRepository

    @Before
    fun setUp() {
        manager = mockk<LocalAppStorage>(relaxed = true)
        every { manager.readAssetsString("FunFacts.txt") } returns listOf(
            "0;Sol;Verdens mest solrike sted;Visste du at det mest solrike bebodde stedet i verden er Yuma i Arizona med 4055 soltimer i året?\n",
            "1;Sol;Norges mest solrike sted;Visste du at Grimstad er den byen i Norge med flest soldager?\n",
            "2;Sol; Sola er en stjerne!; Visste du at solen er den nærmeste stjernen til jorden?\n",
            "3;Sol; Solas avstand til jorden; Visste du at avstanden mellom sola og jorden er omtrent 150 000 000 km? Lyset fra sola bruker dermed 8 minutter og 20 sekunder på veien til oss.\n",
            "4;Sol; Solas alder; Visste du at sola er minst 4,5 milliarder år gammel? Jorden er ca. like gammel!\n",
            "5;Sol; Solas temperatur; Visste du at solas synlige overflate stråler ved en temperatur på nær 5500 grader celsius?\n",
            "6;Overskyet;Hva skyer er laget av?;Visste du at skyer er samlinger av små vanndråper eller iskrystaller som er så små at de henger i lufta?\n",
            "7;Overskyet;Hvorfor er skyer hvite?; Visste du at skyer er normalt hvite fordi lyset som treffer dem blir reflektert i utallige små iskrystaller og mikroskopiske vanndråper, noe som gjør at hvitt sollys blir reflektert i alle retninger, og skyen ser hvit ut.\n",
            "8;Overskyet; Mørke skyer er hvite på andre siden; Visste du at mørke skyer er hvite på andre siden? Dett er fordi store deler av det hvite sollyset reflekteres tilbake til solen, mens mindre lys trenger gjennom skyen.\n",
            "9;Overskyet;Hvorfor kan mørke skyer bety regn?; Visste du at mørke skyer ofte kan tyde på at det vil bli regn, fordi de ofte inneholder større vanndråper, som gjør at mindre lys trenger gjennom og gjør skyene mørke. \n",
            "10;Regn; Regndråpenes størrelse og hastighet; Visste du at en vanlig regndråpe har diameter en til to millimeter og fallhastighet cirka fem meter per sekund? \n",
            "11;Regn;Regndråpe-fasong; Visste du at regndråper faktisk ikke er formet som dråper, men endrer både form og størrelse jo nærmere de kommer bakken? De starter som runde og ligner mer på en sopp, før de til slutt ser mer ut som fallskjermer i det de treffer bakken!\n",
            "12;Regn;Hvor mye vann/is dekker jorden; Visste du at hele 75% av jorden er dekt i vann eller is?\n",
            "13;Regn;Vannsyklus; Visste du at alt vann på jorden går i en endeløs syklus som som begynte for over 3.8 milliarder år siden? Det vil si at det vannet vi for eksempel drikker i dag egentlig er kjempe gammelt, men en runde i syklusen gjør at det blir friskt igjen!\n",
            "14;Regn; Hvor i verden regner det mest?; Visste du at Kauai på Hawaii er det stedet i verden hvor det regner mest i året i gjennomsnitt?\n",
            "15;Regn; Rødt regn; Visste du at noen ganger kan regnet som faller mot bakken inneholde sand fra ørkener som har blir virvlet opp fra bakken og fraktet langt med vinden. Dette gjør regnet rødt! \n",
            "16;Snø;Norges snørekord;Visste du at Norgesrekorden for snødybde er på 585 cm (altså nesten 6 meter)? Den ble målt på Grjotrusti i Hordaland i april 1918.\n",
            "17;Snø;Ingen snøkrystaller er like; Visste du at en snøkrystalls form er bestemt av trykket og temperaturen den blir dannet ved? Derfor er det ingen snøkrystaller som er like!\n",
            "18;Snø; Hva er egentlig sludd?; Visste du at sludd er smeltende snø, eller regn og snø som faller mot bakken samtidig?\n",
            "19;Lyn; Hvor langt unna er lynet?; Visste du at du kan finne ut av hvor langt una lynet er ved å telle sekunder fra du ser lynet til du hører tordenbraket? Lyden beveger seg ca. 330 meter per sekund, så dersom du ganger antall sekunder du har telt med 330, så finner du ca. avstand til der lynet slo ned!\n",
            "20;Lyn; Ikke alt lyn treffer bakken; Visste du at lyn både kan utløses innenfor én sky, mellom to forskjellige skyer, eller mellom en sky og bakken? Det er faktisk bare 25 - 35 prosent av alle lyn som treffer bakken, og derfor vil mye av lynet som oppstår ikke være synlig for oss fra bakken.\n",
            "21;Vind;Mest vindfulle stedet på planeten;Visste du at Cape Farewell på Grønland er det mest vindfulle stedet på planeten?\n",
            "22;Vind;Ulike vindretninger; Visste du at selv om vinden vanligvis blåser bortover langs bakken, kan vinden også blåse både oppover og nedover?\n",
            "23;Vind;Sterkeste vind målt; Visste du at den sterkeste vinden målt noen gang ble målt på øya Barrow på vestkysten av Australia i 1996? Vindkastet hadde en styrke på 113,2 sekundmeter, neo som tilsvarer 408 km/t.\n",
            "24;Kaldt;Verdens kulderekord;Visste du at den kaldeste temperaturen som er offisielt målt noen gang er -89.2 grader? Dette ble målt på en værstasjon i Antarktis 21. juli i 1983! Brrrr!\n",
            "25;Varmt;Norges varmerekord;Visste du at varmerekorden i Norge er 35,6 grader? Temperaturen ble målt i Nesbyen i Buskerud i 1970.\n"
        )
        repo = FunFactsRepository(manager)
    }

    @Test
    fun allReading() {
        val x = repo.getFacts()
        assert(x.isNotEmpty())
    }

    @Test
    fun categoryReading() {
        assert(repo.getFactsOfCategory(Categories.TEMPERATUR).isNotEmpty())
        assert(repo.getFactsOfCategory(Categories.LYN_OG_TORDEN).isNotEmpty())
        assert(repo.getFactsOfCategory(Categories.NEDBOR).isNotEmpty())
        assert(repo.getFactsOfCategory(Categories.SKYER_OG_TAKE).isNotEmpty())
        assert(repo.getFactsOfCategory(Categories.SOL_OG_FINVAER).isNotEmpty())
    }

    @Test
    fun findFact() {
        assert(repo.findFact("1").content != "")
        assert(repo.findFact("5").content != "")
        assert(repo.findFact("7").content != "")
        assert(repo.findFact("-99999").content == "")
    }
}