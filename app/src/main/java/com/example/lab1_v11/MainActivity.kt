package com.example.lab1_v11

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private lateinit var etNumbersInput: EditText
    private lateinit var tvAverageValue: TextView
    private lateinit var tvResult: TextView
    private lateinit var btnCalculate: Button
    private lateinit var btnGenerateRandom: Button

    private var numbers = List(15) { Random.nextInt(1, 50) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumbersInput = findViewById(R.id.etNumbersInput)
        tvAverageValue = findViewById(R.id.tvAverageValue)
        tvResult = findViewById(R.id.tvResult)
        btnCalculate = findViewById(R.id.btnCalculate)
        btnGenerateRandom = findViewById(R.id.btnGenerateRandom)

        updateInputField()
        tvResult.visibility = android.view.View.GONE

        btnCalculate.setOnClickListener {
            calculateDeviations()
        }

        btnGenerateRandom.setOnClickListener {
            generateRandomNumbers()
        }
    }

    private fun updateInputField() {
        etNumbersInput.setText(numbers.joinToString(", "))
    }

    private fun generateRandomNumbers() {
        numbers = List(15) { Random.nextInt(1, 50) }
        updateInputField()
        tvResult.visibility = android.view.View.GONE
        tvAverageValue.text = "Среднее: --"
    }

    private fun parseInputToNumbers(input: String): List<Int> {
        val result = mutableListOf<Int>()
        val parts = input.split(",")
        for (part in parts) {
            val cleanPart = part.trim()
            if (cleanPart.isNotEmpty()) {
                try {

                    val number = cleanPart.toInt()
                    result.add(number)
                } catch (e: Exception) {

                }
            }
        }

        return result
    }

    private fun calculateDeviations() {
        val inputText = etNumbersInput.text.toString()
        if (inputText.trim() == "") {
            Toast.makeText(this, "Введите числа!", Toast.LENGTH_SHORT).show()
            return
        }

        val parsedNumbers = parseInputToNumbers(inputText)

        if (parsedNumbers.isEmpty()) {
            Toast.makeText(this, "Не удалось распознать числа. Введите числа через запятую (например: 1, 2, 3)", Toast.LENGTH_SHORT).show()
            return
        }

        numbers = parsedNumbers

        val processor = NumbersProcessor(numbers)
        val average = processor.calculateAverage()
        val count = processor.countDeviationsFromAverage(5.0)

        tvAverageValue.text = "Среднее: ${String.format("%.2f", average)}"
        tvResult.text = "Элементов, отличающихся на 5: $count (всего чисел: ${numbers.size})"
        tvResult.visibility = android.view.View.VISIBLE
    }
}