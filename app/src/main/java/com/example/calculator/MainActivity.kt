package com.example.tipcalc

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var rootLayout: LinearLayout
    private lateinit var orderInput: EditText
    private lateinit var dishesInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createInterface()
    }

    private fun createInterface() {
        rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 30, 40, 30)
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "Калькулятор чаевых"
            textSize = 25f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }
        rootLayout.addView(title)

        addLabel("Сумма заказа:")
        orderInput = EditText(this).apply {
            hint = "Введите сумму заказа"
            inputType = 8194 // numberDecimal
        }
        rootLayout.addView(orderInput)

        addLabel("Количество блюд:")
        dishesInput = EditText(this).apply {
            hint = "Введите количество блюд"
            inputType = 2 // number
        }
        rootLayout.addView(dishesInput)

        setContentView(rootLayout)
    }

    private fun addLabel(textValue: String) {
        val label = TextView(this).apply {
            text = textValue
            textSize = 18f
            setTextColor(Color.BLACK)
            setPadding(0, 25, 0, 5)
        }
        rootLayout.addView(label)
    }
}