package com.example.kmpapp

expect class DateFormatterCommon {
    fun dateFormat(timeInMillis: Long): String
}