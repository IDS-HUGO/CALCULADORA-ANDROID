package com.hugodev.calculadorabasica.login.presentation.viewmodel

import LoginViewModel
import com.hugodev.calculadorabasica.login.domain.usecase.LoginUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class LoginViewModelFactory (
    private val loginUseCase : LoginUseCase
) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(useCase = loginUseCase) as T
    }

}
