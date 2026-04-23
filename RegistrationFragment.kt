package com.example.mypro

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

class RegistrationFragment : Fragment() {

    private lateinit var etLogin: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    companion object {
        private const val PREF_NAME = "LoginPrefs"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"
        private const val KEY_FIRST_RUN = "first_run"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_registration, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etLogin = view.findViewById(R.id.etLogin)
        etPassword = view.findViewById(R.id.etPassword)
        btnLogin = view.findViewById(R.id.btnLogin)

        val sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val savedLogin = sharedPreferences.getString(KEY_LOGIN, "") ?: ""
        val savedPassword = sharedPreferences.getString(KEY_PASSWORD, "") ?: ""

        etLogin.setText(savedLogin)
        etPassword.setText(savedPassword)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                Snackbar.make(view, "Введите логин и пароль", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val isFirstRun = sharedPreferences.getBoolean(KEY_FIRST_RUN, true)

            if (isFirstRun) {
                sharedPreferences.edit()
                    .putString(KEY_LOGIN, login)
                    .putString(KEY_PASSWORD, password)
                    .putBoolean(KEY_FIRST_RUN, false)
                    .apply()

                openCalculator()
            } else {
                if (login == savedLogin && password == savedPassword) {
                    sharedPreferences.edit()
                        .putString(KEY_LOGIN, login)
                        .putString(KEY_PASSWORD, password)
                        .apply()

                    openCalculator()
                } else {
                    Snackbar.make(view, "Неверный логин или пароль", Snackbar.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun openCalculator() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, MainFragment())
            .addToBackStack(null)
            .commit()
    }
}
