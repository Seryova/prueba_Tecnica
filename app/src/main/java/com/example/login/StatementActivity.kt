package com.example.login

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.login.databinding.ActivityStatementBinding

class StatementActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStatementBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStatementBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Toolbar propia, sin el título por defecto (usamos el TextView centrado)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // 2. Usuario recibido desde LoginActivity
        val user = intent.getStringExtra(EXTRA_USER).orEmpty()
        binding.tvWelcome.text = getString(R.string.welcome, user)

        // 3. Cargar FragmentStatement solo la primera vez (no al girar la pantalla)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentStatement())
                .commit()
        }

        // 4. Logout y Confirmar: finalizar esta Activity y volver al Login
        binding.btnLogout.setOnClickListener { finish() }
        binding.btnConfirm.setOnClickListener { finish() }
    }

    companion object {
        const val EXTRA_USER = "extra_user"
    }
}