package com.example.medisecure.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medisecure.R
import com.example.medisecure.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val TAG = "LoginActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate via ViewBinding (requires viewBinding = true in module build.gradle)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Optional: start animation if resource exists and content view is present
        try {
            val anim = AnimationUtils.loadAnimation(this, R.anim.enter_from_bottom)
            // binding.content is available only if the layout has android:id="@+id/content"
            binding.content?.startAnimation(anim)
        } catch (ex: Exception) {
            Log.d(TAG, "Optional animation not applied: ${ex.message}")
        }

        // Login button behavior
        binding.btnLogin.setOnClickListener { view ->
            // small feedback
            view.animate().scaleX(0.98f).scaleY(0.98f).setDuration(80).withEndAction {
                view.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()

            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (!isValidEmail(email)) {
                binding.etEmail.error = "Enter valid email"
                binding.etEmail.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 4) {
                binding.etPassword.error = "Password should be at least 4 characters"
                binding.etPassword.requestFocus()
                return@setOnClickListener
            }

            Toast.makeText(this, "Welcome, ${email.substringBefore('@')}", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.fade_out)
            finish()
        }
    }

    private fun isValidEmail(email: String): Boolean =
        android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}
