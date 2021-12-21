package com.example.simplecalculator

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.AttributeSet
import android.view.View
import com.example.simplecalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonAdd.setOnClickListener {
            val (num1, num2) = getNumbers()
            binding.result.text = (num1 + num2).toString()
        }

        binding.buttonSubtract.setOnClickListener {
            val (num1, num2) = getNumbers()
            binding.result.text = (num1 - num2).toString()
        }

        binding.buttonMultiply.setOnClickListener {
            val (num1, num2) = getNumbers()
            binding.result.text = (num1 * num2).toString()
        }

        binding.buttonDivide.setOnClickListener {
            val (num1, num2) = getNumbers()
            binding.result.text = (num1 / num2).toString()
        }
    }

    private fun getNumbers(): Pair<Double, Double> {
        return getValidInput(binding.num1.text.toString()) to getValidInput(binding.num2.text.toString())
    }

    private fun getValidInput(numText: String): Double {
        return if (numText.isNotEmpty() && numText.isNotBlank()) numText.toDouble() else 0.0
    }
}