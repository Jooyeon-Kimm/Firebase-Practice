package com.app.firebase.practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.app.firebase.practice.ui.HomeScreen
import com.app.firebase.practice.ui.LoginScreen
import com.app.firebase.practice.ui.theme.PracticeTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.auth


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface {
                    val nav = rememberNavController()
                    val isLoggedIn = Firebase.auth.currentUser != null
                    NavHost(
                        navController = nav,
                        startDestination = if (isLoggedIn) "home" else "login"
                    ) {
                        composable("login") {
                            LoginScreen(
                                onLoggedIn = { nav.navigate("home") { popUpTo("login") { inclusive = true } } }
                            )
                        }
                        composable("home") {
                            HomeScreen(
                                onSignOut = {
                                    Firebase.auth.signOut()
                                    nav.navigate("login") { popUpTo("home") { inclusive = true } }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}