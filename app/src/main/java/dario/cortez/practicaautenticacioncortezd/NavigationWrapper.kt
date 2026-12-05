package dario.cortez.practicaautenticacioncortezd

import dario.cortez.practicaautenticacioncortezd.presentation.initial.InitialScreen
import dario.cortez.practicaautenticacioncortezd.presentation.login.LoginScreen
import dario.cortez.practicaautenticacioncortezd.presentation.signup.SignUpScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dario.cortez.practicaautenticacioncortezd.presentation.home.HomeScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth){
    NavHost(navController = navHostController, startDestination = "initial"){
        composable("initial"){
            InitialScreen(navigateToLogin = { navHostController.navigate("logIn")},
                navigateToSignUp = { navHostController.navigate("singUp")}
            )
        }
        composable("logIn"){
            LoginScreen(auth){ navHostController.navigate("home")}
        }
        composable("singUp"){
            SignUpScreen(auth)
        }
        composable("Home"){
            HomeScreen()
        }
    }
}