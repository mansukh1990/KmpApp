package com.example.kmpapp

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual class DateFormatterCommon {
    actual fun dateFormat(timeInMillis: Long): String {
        val date = Date(timeInMillis)
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return formatter.format(date)
    }
}