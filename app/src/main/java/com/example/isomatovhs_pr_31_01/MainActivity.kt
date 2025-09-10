package com.example.isomatovhs_pr_31_01

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var pref: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
    private lateinit var loginEditText: EditText
    private lateinit var passwordEditText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.bank)

        // Инициализация SharedPreferences
        pref = getSharedPreferences("my", Context.MODE_PRIVATE)
        editor = pref.edit()

        // Инициализация EditText
        loginEditText = findViewById(R.id.login)
        passwordEditText = findViewById(R.id.password)
    }

    fun goCreditCalc(view: View) {
        val login = loginEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()

        when {
            login.isEmpty() -> {
                loginEditText.hint = "Логин обязателен"
                loginEditText.requestFocus()
                Toast.makeText(this, "Введите логин и пароль", Toast.LENGTH_SHORT).show()
            }
            password.isEmpty() -> {
                passwordEditText.hint = "Пароль обязателен"
                passwordEditText.requestFocus()
                Toast.makeText(this, "Введите логин и пароль", Toast.LENGTH_SHORT).show()
            }
            else -> {
                if (checkLogin(login, password)) {
                    val intent = Intent(this, Credit_Calc::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun checkLogin(login: String, password: String): Boolean {
        val count = pref.getInt("count", 0)

        if (count == 0) {
            // Первый вход - проверяем стандартные учетные данные
            if (login == "ects" && password == "ects2023") {
                editor.putInt("count", 1)
                editor.putString("login", login)
                editor.putString("password", password)
                editor.apply()
                return true
            }
            return false
        } else {
            // Повторный вход - проверяем сохраненные данные
            val savedLogin = pref.getString("login", "") ?: ""
            val savedPassword = pref.getString("password", "") ?: ""
            return login == savedLogin && password == savedPassword
        }
    }
}