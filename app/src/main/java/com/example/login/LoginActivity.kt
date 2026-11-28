package com.example.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.login.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener { onLoginClicked() }
    }

    private fun onLoginClicked() {
        val user = binding.etUser.text.toString().trim()
        val password = binding.etPassword.text.toString()

        // Primera regla que falle = mensaje a mostrar; null = todo correcto
        val error = when {
            user.isEmpty() || password.isEmpty() -> getString(R.string.error_required)
            user.length < MIN_USER -> getString(R.string.error_user_length)
            password.length < MIN_PASSWORD -> getString(R.string.error_password_length)
            else -> null
        }

        if (error != null) {
            showAlert(error)
            return
        }

        // Validaciones correctas: ir a StatementActivity enviando el usuario
        val intent = Intent(this, StatementActivity::class.java)
        intent.putExtra(StatementActivity.EXTRA_USER, user)
        startActivity(intent)
    }

    private fun showAlert(message: String) {
        AlertDialog.Builder(this)
            .setTitle(R.string.alert_title)
            .setMessage(message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        // Al regresar de StatementActivity se limpia la contraseña
        binding.etPassword.text.clear()
    }

    companion object {
        private const val MIN_USER = 8
        private const val MIN_PASSWORD = 6
    }
}