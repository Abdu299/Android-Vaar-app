package no.uio.ifi.in2000.team1.vrapp.ui

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.BottomNavigation
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import no.uio.ifi.in2000.team1.vrapp.ui.bottombaricon.Home
import no.uio.ifi.in2000.team1.vrapp.ui.bottombaricon.Idea
import no.uio.ifi.in2000.team1.vrapp.ui.bottombaricon.Quiz

data class BottomNavigationBarItem(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val hasNews: Boolean,
    val badgeCount: Int? = null,
    val color: Color = Color.White,
    val containerColor: Color = Color.DarkGray
)


@Composable
fun MainScreen(
    navController: NavController,
    selectedItemIndex: Int = 1,
    onItemSelected: (Int) -> Unit
) {
    val items = listOf(
        BottomNavigationBarItem(
            title = "Funfacts",
            selectedIcon = Idea,
            unselectedIcon = Idea,
            hasNews = false,
        ),
        BottomNavigationBarItem(
            title = "Home",
            selectedIcon = Home,
            unselectedIcon = Home,
            hasNews = false,
        ),
        BottomNavigationBarItem(
            title = "Quiz",
            selectedIcon = Quiz,
            unselectedIcon = Quiz,
            hasNews = false,
        ),
    )

    BottomNavigation(modifier = Modifier.height(60.dp), backgroundColor = Color(0xFF093D5F)) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                    indicatorColor = Color(
                        0xffFFFFEB
                    )
                ),
                selected = selectedItemIndex == index,
                onClick = {
                    if (selectedItemIndex != index) {
                        onItemSelected(index) // This now calls the passed lambda function
                        navController.navigate(item.title) {
                            // Prevent navigation to the same screen in the stack
                            launchSingleTop = true
                        }
                    }                    // The actual navigation is handled in the NavSys composable
                },
                icon = {
                    BadgedBox(
                        badge = {
                            if (item.badgeCount != null) {
                                Badge {
                                    Text(text = item.badgeCount.toString())
                                }
                            } else if (item.hasNews) {
                                Badge()
                            }
                        }
                    ) {
                        Icon(
                            modifier = Modifier.size(28.dp),
                            imageVector = if (selectedItemIndex == index) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.title,
                            tint = Color(0xFF378BC4),
                        )
                    }
                }
            )
        }
    }
}

/*
@Preview
@Composable
fun PreviewMainScreen() {
    MainScreen()
}
*/