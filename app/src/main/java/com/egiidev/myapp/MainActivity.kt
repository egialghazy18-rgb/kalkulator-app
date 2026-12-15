package com.example.kalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var currentInput = ""
    private var currentOperator: String? = null
    private var firstOperand: Double? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot, R.id.btnAdd, R.id.btnSubtract, R.id.btnMultiply,
            R.id.btnDivide, R.id.btnEquals, R.id.btnClear
        )

        buttons.forEach { buttonId ->
            findViewById<Button>(buttonId).setOnClickListener { onButtonClick(it as Button) }
        }
    }

    private fun onButtonClick(button: Button) {
        when (button.id) {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot -> {
                currentInput += button.text
                updateDisplay()
            }
            R.id.btnAdd, R.id.btnSubtract, R.id.btnMultiply, R.id.btnDivide -> {
                if (currentInput.isNotEmpty()) {
                    firstOperand = currentInput.toDouble()
                    currentOperator = button.text.toString()
                    currentInput = ""
                }
            }
            R.id.btnEquals -> {
                if (firstOperand != null && currentOperator != null && currentInput.isNotEmpty()) {
                    val secondOperand = currentInput.toDouble()
                    val result = when (currentOperator) {
                        "+" -> firstOperand!! + secondOperand
                        "-" -> firstOperand!! - secondOperand
                        "*" -> firstOperand!! * secondOperand
                        "/" -> firstOperand!! / secondOperand
                        else -> 0.0
                    }
                    currentInput = result.toString()
                    firstOperand = null
                    currentOperator = null
                    updateDisplay()
                }
            }
            R.id.btnClear -> {
                currentInput = ""
                firstOperand = null
                currentOperator = null
                updateDisplay()
            }
        }
    }

    private fun updateDisplay() {
        display.text = if (currentInput.isEmpty()) "0" else currentInput
    }
}