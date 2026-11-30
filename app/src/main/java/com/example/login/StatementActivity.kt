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

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        val user = intent.getStringExtra(EXTRA_USER).orEmpty()
        binding.tvWelcome.text = getString(R.string.welcome, user)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentStatement())
                .commit()
        }

        binding.btnLogout.setOnClickListener { finish() }
        binding.btnConfirm.setOnClickListener { finish() }
    }

    companion object {
        const val EXTRA_USER = "extra_user"
    }
}