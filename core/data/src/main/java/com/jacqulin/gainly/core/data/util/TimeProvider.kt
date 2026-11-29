package com.jacqulin.gainly.core.data.util

import java.time.LocalDate

interface TimeProvider {
    fun now(): LocalDate
}
