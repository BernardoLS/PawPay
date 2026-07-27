package com.bernardols.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bernardols.datastore.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val tokenManager: TokenManager
) : ViewModel() {
    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    fun onEmailChange(newEmail: String) {
        email =newEmail
    }

    fun onPasswordChange(newPassword: String) {
        password = newPassword
    }

    fun simulateLogin(onSuccess: () -> Unit) {
        viewModelScope.launch {
            tokenManager.saveToken("pawpay_jwt_token_exemplo_123456")
            onSuccess()
        }
    }
}