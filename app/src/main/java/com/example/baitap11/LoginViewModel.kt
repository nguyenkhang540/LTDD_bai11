package com.example.baitap11

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = DBHelper(application)

    val username = MutableLiveData<String>()
    val password = MutableLiveData<String>()

    private val _loginSuccess = MutableLiveData<Boolean>()
    val loginSuccess: LiveData<Boolean> get() = _loginSuccess

    private val _navigateToRegister = MutableLiveData<Boolean>()
    val navigateToRegister: LiveData<Boolean> get() = _navigateToRegister

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    fun onLoginClicked() {
        val user = username.value
        val pass = password.value

        if (user.isNullOrEmpty() || pass.isNullOrEmpty()) {
            _message.value = "Vui lòng nhập tất cả các trường"
        } else {
            if (dbHelper.checkusernamepassword(user, pass)) {
                _message.value = "Đăng nhập thành công"
                _loginSuccess.value = true
            } else {
                _message.value = "Thông tin không hợp lệ"
                _loginSuccess.value = false
            }
        }
    }

    fun onRegisterClicked() {
        _navigateToRegister.value = true
    }
    
    fun onNavigationComplete() {
        _navigateToRegister.value = false
        _loginSuccess.value = false
    }
}
