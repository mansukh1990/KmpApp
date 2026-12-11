package com.example.kmpapp

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSLocale
import platform.Foundation.currentLocale
import platform.Foundation.dateWithTimeIntervalSince1970

actual class DateFormatterCommon {

    private val formatter = NSDateFormatter()
        .apply {
            dateFormat = "dd/MM/yyyy"
            locale = NSLocale.currentLocale()
        }

    actual fun dateFormat(timeInMillis: Long): String {
        val seconds = timeInMillis / 1000.0
        val date = NSDate.dateWithTimeIntervalSince1970(seconds)

        return formatter.stringFromDate(date)

    }
}