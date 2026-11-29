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

        //Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // se recibe usuario
        val user = intent.getStringExtra(EXTRA_USER).orEmpty()
        binding.tvWelcome.text = getString(R.string.welcome, user)

        // cargar fragmento
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentStatement())
                .commit()
        }

        // finaliza actividad y vuelve al login
        binding.btnLogout.setOnClickListener { finish() }
        binding.btnConfirm.setOnClickListener { finish() }
    }

    companion object {
        const val EXTRA_USER = "extra_user"
    }
}