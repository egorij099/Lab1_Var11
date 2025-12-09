package com.example.lab1_v11

class NumbersProcessor(private val numbers: List<Int>) {

    fun calculateAverage(): Double {
        return if (numbers.isEmpty()) 0.0
        else numbers.sum().toDouble() / numbers.size
    }

    fun countDeviationsFromAverage(limit: Double): Int {
        val average = calculateAverage()
        return numbers.count { Math.abs(it - average) >= limit }
    }
}