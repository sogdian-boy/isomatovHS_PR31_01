package com.example.isomatovhs_pr_31_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView

class Raschet : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculation)

        displayResults()
    }

    private fun displayResults() {
        val creditAmount = intent.getIntExtra("CREDIT_AMOUNT", 0)
        val time = intent.getIntExtra("TIME", 0)
        val monthlyPayment = intent.getDoubleExtra("MONTHLY_PAYMENT", 0.0)

        findViewById<TextView>(R.id.textView5).text = "Сумма кредита: $creditAmount руб"
        findViewById<TextView>(R.id.textView7).text = "Срок кредита: $time месяцев"
        findViewById<TextView>(R.id.textView6).text = "Ежемесячный платеж: ${String.format("%.2f", monthlyPayment)} руб"
    }

    fun GoMath(view: View) {
        // Возврат на главный экран
        val intent = Intent(this@Raschet, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}