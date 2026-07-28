package com.bernardols.home.view.screens

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(): ViewModel() {

    fun logout(onLogoutFinished: () -> Unit) {
        //Logout actions
        onLogoutFinished()
    }
}