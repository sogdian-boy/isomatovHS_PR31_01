package com.example.isomatovhs_pr_31_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast

class Credit_Calc : AppCompatActivity() {

    private lateinit var seekBar: SeekBar
    private lateinit var timeText: EditText
    private lateinit var monthlyPaymentText: TextView
    private var creditAmount = 30000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.credit_calculator)

        // Инициализация после setContentView
        seekBar = findViewById(R.id.seekBar)
        timeText = findViewById(R.id.timeText)
        monthlyPaymentText = findViewById(R.id.textView10)

        setupSeekBar()
    }

    private fun setupSeekBar() {
        seekBar.min = 30000
        seekBar.max = 100000
        seekBar.progress = 30000

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                creditAmount = progress
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    fun goback(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    fun GoMath(view: View) {
        val timeString = timeText.text.toString().trim()

        if (timeString.isEmpty()) {
            Toast.makeText(this, "Введите срок кредита", Toast.LENGTH_SHORT).show()
            timeText.requestFocus()
            return
        }

        val time = timeString.toIntOrNull()
        if (time == null || time <= 0) {
            Toast.makeText(this, "Введите корректный срок кредита", Toast.LENGTH_SHORT).show()
            timeText.requestFocus()
            return
        }

        // Рассчитываем ежемесячный платеж
        val monthlyPayment = calculateMonthlyPayment(creditAmount, time)
        monthlyPaymentText.text = "${String.format("%.2f", monthlyPayment)} руб"

        // Переходим на экран расчета
        val intent = Intent(this, Raschet::class.java).apply {
            putExtra("CREDIT_AMOUNT", creditAmount)
            putExtra("TIME", time)
            putExtra("MONTHLY_PAYMENT", monthlyPayment)
        }
        startActivity(intent)
    }

    private fun calculateMonthlyPayment(amount: Int, timeMonths: Int): Double {
        return when {
            timeMonths <= 12 -> {
                // До 1 года: сумма/срок + сумма*5.9%
                (amount / timeMonths.toDouble()) + (amount * 0.059)
            }
            timeMonths <= 24 -> {
                // 1-2 года: сумма/срок + (сумма-выплаченное за 12 мес)*5.1%
                val monthly = amount / timeMonths.toDouble()
                val paidInFirstYear = monthly * 12
                val remainingAmount = amount - paidInFirstYear
                monthly + (remainingAmount * 0.051)
            }
            else -> {
                // Более 2 лет: сумма/срок + (сумма-выплаченное за n месяцев)*4.2%
                val monthly = amount / timeMonths.toDouble()
                val paidAmount = monthly * 24
                val remainingAmount = amount - paidAmount
                monthly + (remainingAmount * 0.042)
            }
        }
    }
}