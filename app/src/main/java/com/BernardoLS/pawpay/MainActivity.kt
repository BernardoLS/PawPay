package com.bernardols.pawpay

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bernardols.pawpay.ui.theme.PawPayTheme
import com.bernardols.auth.BiometricAuthManager
import com.bernardols.auth.LoginScreen
import com.bernardols.auth.LoginViewModel
import com.bernardols.home.view.screens.HomeScreen
import com.bernardols.home.view.screens.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : FragmentActivity() {

    @Inject
    lateinit var biometricAuthManager: BiometricAuthManager

    private val loginViewModel: LoginViewModel by viewModels()
    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PawPayTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "login_screen"
                ) {
                    composable("login_screen") {
                        LoginScreen(
                            viewModel = loginViewModel,
                            onLoginSuccess = {
                                Toast.makeText(this@MainActivity, "Login efetuado com sucesso", Toast.LENGTH_SHORT ).show()
                            },
                            onBiometricClick =  {
                                biometricAuthManager.authenticate(
                                    activity = this@MainActivity,
                                    onSuccess = {
                                        Toast.makeText(this@MainActivity, "Biometria confirmada", Toast.LENGTH_SHORT).show()
                                    },
                                    onError = { error ->
                                        Toast.makeText(this@MainActivity, error, Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        )
                    }
                    composable("home_screen") {
                        HomeScreen(
                            viewModel = homeViewModel,
                            onLogoutClick = {
                                navController.navigate("login_screen") {
                                    popUpTo("home_screen") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}


