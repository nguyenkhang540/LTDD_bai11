package com.example.baitap11

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.baitap11.R
import com.example.baitap11.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        viewModel = ViewModelProvider(this)[LoginViewModel::class.java]
        binding.viewModel = viewModel
        binding.lifecycleOwner = this

        viewModel.message.observe(this) { message ->
            if (message.isNotEmpty()) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.loginSuccess.observe(this) { success ->
            if (success) {
                val intent = Intent(applicationContext, MainActivity::class.java)
                intent.putExtra("username", viewModel.username.value)
                startActivity(intent)
                viewModel.onNavigationComplete()
            }
        }

        viewModel.navigateToRegister.observe(this) { navigate ->
            if (navigate) {
                val intent = Intent(applicationContext, RegisterActivity::class.java)
                startActivity(intent)
                viewModel.onNavigationComplete()
            }
        }
    }
}
