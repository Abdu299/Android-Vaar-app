package no.uio.ifi.in2000.team1.vrapp.repoTests

import io.mockk.every
import io.mockk.mockk
import no.uio.ifi.in2000.team1.vrapp.data.repository.QuizRepository
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.utilities.LocalAppStorage
import org.junit.Before
import org.junit.Test

class QuizRepoTests {
    private lateinit var manager: LocalAppStorage
    private lateinit var repo: QuizRepository

    @Before
    fun setUp() {
        manager = mockk<LocalAppStorage>(relaxed = true)
        every { manager.readAssetsString("Quizzes.txt") } returns
                listOf(
                    "//quiz_ID;fun_fact_ID;question;right_answer;wrong_answer;wrong_answer;wrong_answer\n",
                    "0;19;Hvor mange meter i sekundet beveger lyden fra et lynnedslag seg?;330 meter i sekundet;10 meter i sekundet;1 kilometer i sekundet;1 mil i sekundet\n",
                    "1;3;Hvor lang tid bruker lyset fra solen på å nå jorden?;8 min og 20 sek;Et år;1 time;2 sekunder\n",
                    "2;25;Hva er den høyeste temperaturen målt i Norge noen gang?;35.6 grader;52.9 grader;12.5 grader;4.1 grader\n",
                    "3;1;Hva er Norges mest solrike sted?;Grimstad;Kristiansand;Bergen;Trondheim\n",
                    "4;2;Hvilken stjerne er nærmest jorden?;Sola;Nordstjernen;Proxima Centauri;Julestjernen\n",
                    "5;4;Hvor gammel er Sola?;4,5 milliarder år;3 milliarder år;10 millioner år;2000 år\n",
                    "6;5;Hvor varm er overflaten til Sola?;5500 grader celsius;3000 grader celsius;10 000 grader celsius;200 grader celsius\n",
                    "7;6;Hvor høyt opp i lufte ligger skyene?;Mellom 500 og 2000m;Over 3000m;Mellom 200 og 500m;Over 100 000m\n",
                    "8;7;Hvorfor er skyer hvite?;Fordi de reflekterer lyset;Fordi vann er hvitt;Fordi snø er hvitt;Fordi de kommer fra flyet\n",
                    "10;9;Hva kan mørke skyer bety?;At det kan regne;At skyene er sure;At de er forurenset;At de kommer fra fjellet\n",
                    "11;10;Hvor stor er en vanlig regndråpe?;1-8mm i diameter;1-8dm i diameter;100mm i diameter;0.5mm i diameter\n",
                    "12;10;Hva er hastigheten til en regndråpe som faller fra himmelen?;5-9m/s;2m/s;100m/s;20m/s\n",
                    "13;12;Hvor mye vann/is dekker jorden?;75%;30%;50%;99%\n",
                    "14;13;Hvor gammelt er vannet du drikker fra springen?;3.8 milliarder år;1 år;20år;200år\n",
                    "15;14;Hvor i verden regner det mest?;Kauai på Hawaii;Bergen;Regnskogen;Egypt\n",
                    "16;16;Hva er Norgesrekorden for snødybde?;585 cm;100 cm;21 cm;322 cm\n",
                    "17;16;Hvor ble Norgesrekorden for snødybde målt?;Grjotrusti i Hordaland;Stockholm;Tromsø;Oslo\n",
                    "18;16;Når ble Norgesrekorden for snødybde satt?;1918;2020;1616;1999\n",
                    "19;17;Hvor mange former kan en snøkrystall ha?;uendelig mange;2400;96;8765\n",
                    "20;20;Hvor mange prosent av alle lyn-nedslag treffer bakken?;25-35 %;5-10 %;ca. 52 %;100 %\n",
                    "21;21;Hva er det mest \"vindfulle\" stedet på planeten?;Cape Farewell på Grønland;Svalbard;Dubai;Paris\n",
                    "22;23;Hvor mange km/t blåste den sterkeste vinden som noen gang er målt?;408 km/t;206 km/t;37 km/t;1042 km/t\n",
                    "23;23;I hvilket land ble den sterkeste vinden som noen gang er målt, målt?;Australia;Norge;Canada;India\n",
                    "24;24;Hva er den kaldeste temperaturen som noen gang er målt på jorda?;-89.2 grader celsius;-2 grader celsius;-300 grader celsius;0 grader celsius\n",
                    "25;24;Hvor ble den kaldeste temperaturen som noen gang er målt på jorda, målt?;på Antarktis;i Italia;i Spania;på Island\n",
                    "this is supposed to be wrong",
                    "and this;should have;; wrong number of semicolons;",
                    ";;;;;;",
                )
        repo = QuizRepository(manager)
    }

    @Test
    fun testShuffeling() {
        val first = repo.getQuizzesOfCategory(Categories.ALL)
        val second = repo.getQuizzesOfCategory(Categories.ALL)
        assert(first != second)

    }
    /*
    @Test
    fun testFormat(){
        val x = repo.getQuizzesOfCategory(Categories.ALL)
        assert(wrongFormatFinder(x))
    }

    private fun wrongFormatFinder(l:List<Quiz>):Boolean{
        var ret = true
        var retFail = mutableListOf<String>()
        l.forEach { i ->
            if(i.answerAlternatives.size !=4){ret = false;retFail.add("$i has wrong num of answers")}
            if(i.question==""){ret = false}
            if(i.funfact.innhold==""){ret = false}
            if(i.quizId==""){ret = false}
            if(i.rightanswer == ""){ret = false}
        }

        return ret


    }

     */
}