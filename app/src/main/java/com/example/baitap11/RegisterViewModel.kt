package com.example.baitap11

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

class RegisterViewModel(application: Application) : AndroidViewModel(application) {
    private val dbHelper = DBHelper(application)

    val username = MutableLiveData<String>()
    val password = MutableLiveData<String>()
    val rePassword = MutableLiveData<String>()

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    private val _navigateToLogin = MutableLiveData<Boolean>()
    val navigateToLogin: LiveData<Boolean> get() = _navigateToLogin

    fun onRegisterClicked() {
        val user = username.value
        val pass = password.value
        val repass = rePassword.value

        if (user.isNullOrEmpty() || pass.isNullOrEmpty() || repass.isNullOrEmpty()) {
            _message.value = "Vui lòng nhập tất cả các trường"
        } else {
            if (pass == repass) {
                if (!dbHelper.checkusername(user)) {
                    if (dbHelper.insertData(user, pass)) {
                        _message.value = "Đăng ký thành công"
                        _navigateToLogin.value = true
                    } else {
                        _message.value = "Đăng ký thất bại"
                    }
                } else {
                    _message.value = "Tài khoản đã tồn tại! vui lòng đăng nhập"
                }
            } else {
                _message.value = "Mật khẩu không khớp"
            }
        }
    }

    fun onLoginClicked() {
        _navigateToLogin.value = true
    }
    
    fun onNavigationComplete() {
        _navigateToLogin.value = false
    }
}
