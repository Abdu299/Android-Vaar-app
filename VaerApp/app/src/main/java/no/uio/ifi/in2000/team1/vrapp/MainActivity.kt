package no.uio.ifi.in2000.team1.vrapp

import android.Manifest
import android.content.Context
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.zIndex
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import no.uio.ifi.in2000.team1.vrapp.data.repository.PreferencesRepository
import no.uio.ifi.in2000.team1.vrapp.model.funfacts.Categories
import no.uio.ifi.in2000.team1.vrapp.ui.MainScreen
import no.uio.ifi.in2000.team1.vrapp.ui.funFacts.FactsCategoryScreen
import no.uio.ifi.in2000.team1.vrapp.ui.funFacts.FunFactsScreen
import no.uio.ifi.in2000.team1.vrapp.ui.homePage.HomePageScreen
import no.uio.ifi.in2000.team1.vrapp.ui.quiz.QuizCatScreenNew
import no.uio.ifi.in2000.team1.vrapp.ui.quiz.QuizCategoryScreen
import no.uio.ifi.in2000.team1.vrapp.utilities.GlobalStorageManager
import no.uio.ifi.in2000.team1.vrapp.utilities.LocalAppStorage
import no.uio.ifi.in2000.team1.vrapp.utilities.LocationCallback
import no.uio.ifi.in2000.team1.vrapp.utilities.LocationRequest
import no.uio.ifi.in2000.team1.vrapp.utilities.NetworkConnectivityService
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager
import no.uio.ifi.in2000.team1.vrapp.utilities.notifications.MyApp

class MainActivity : ComponentActivity() {
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private val locationCallback = object : LocationCallback {
        override fun onLocationResult(locationResult: List<Double>?) {
            if (locationResult != null) {
                val (lat, lon) = locationResult
                PreferencesRepository.setLat(lat.toFloat())
                PreferencesRepository.setLon(lon.toFloat())
            }
        }

        override fun onPermissionDenied() {
        }
    }
    private val requestPermission =
        this.registerForActivityResult(RequestMultiplePermissions()) { permissions ->
            permissions.forEach { actionMap ->
                when (actionMap.key) {
                    Manifest.permission.POST_NOTIFICATIONS -> {
                        if (actionMap.value) {
                            MyApp()
                        }
                    }

                    Manifest.permission.ACCESS_FINE_LOCATION -> {
                        if (actionMap.value) {
                            LocationRequest.fetchLocation(
                                this,
                                fusedLocationClient,
                                locationCallback
                            )

                        } else {
                            locationCallback.onPermissionDenied()

                        }
                    }
                }
            }
        }


    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // IKKE RØR
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
            requestPermission.launch(
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            )
            val context = this
            val sharedPref = this.getSharedPreferences("settings", Context.MODE_PRIVATE)
            val storageManger = LocalAppStorage(context = context)
            PreferencesManager.init(sharedPref)
            GlobalStorageManager.init(storageManger)
            LocationRequest.fetchLocation(context, fusedLocationClient, locationCallback)
            MyApp()


            NavSys(NetworkConnectivityService(this))


        }
    }
}


@Composable
fun NavSys(network: NetworkConnectivityService) {
    val navController = rememberNavController()
    val bottomItems = listOf("FunFacts", "Home", "Quiz")

    // Observe NavController's current destination to update the selected bottom bar item
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    var currentDestination = navBackStackEntry?.destination?.route
    //Check to change the item in focus in bottom bar to funfact when in specific Funfact category screens
    if (navBackStackEntry?.destination?.route?.contains("CategoryScreen") == true) {
        currentDestination = "FunFacts"
    }

    // Set the selectedItemIndex based on the current destination, defaulting to the index of "Home" if none is matched
    var selectedItemIndex by remember { mutableIntStateOf(bottomItems.indexOf("Home")) }

    // Update the selectedItemIndex based on the current navigation route
    val currentIndex = bottomItems.indexOfFirst { it == currentDestination }
    if (currentIndex >= 0) {
        selectedItemIndex = currentIndex
    }
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(

        bottomBar = {
            // Pass the selectedItemIndex and a lambda function to update it
            MainScreen(navController, selectedItemIndex) { index ->
                selectedItemIndex = index
                navController.navigate(bottomItems[index]) {
                    popUpTo(navController.graph.startDestinationId)
                    launchSingleTop = true
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .zIndex(200f),
            contentAlignment = Alignment.TopCenter
        ) {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
        NavHost(
            navController = navController,
            startDestination = "Home",
            Modifier.padding(innerPadding)
        ) {
            composable("Home") {
                HomePageScreen(navController, snackbarHostState, network)
            }
            composable("FunFacts") {
                FunFactsScreen(navController)
            }
            composable("Quiz") {
                // AccountScreen(navController)
                QuizCategoryScreen(navController = navController)
            }
            //navigation tagets for vategory facts screen
            composable(
                "CategoryScreen/{CategoryName}",
                arguments = listOf(navArgument("CategoryName") { type = NavType.StringType })
            ) { entry ->
                val categoryName = entry.arguments?.getString("CategoryName") ?: ""
                FactsCategoryScreen(
                    category = Categories.valueOf(categoryName),
                    navController = navController
                )
            }
            composable("MainQuizScreen") {
                //MainQuizScreen(navController=navController)
            }
            composable("QuizScreen/{QuizCategory}", arguments = listOf(navArgument("QuizCategory") {
                type = NavType.StringType
            })) { entry ->
                val quizCategory = entry.arguments?.getString("QuizCategory") ?: ""
                //QuizCategoryScreen(category = Categories.valueOf(QuizCategory),navCont= navController)
                QuizCatScreenNew(
                    category = Categories.valueOf(quizCategory),
                    navController = navController
                )

            }
        }
    }
}







