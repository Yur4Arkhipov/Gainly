package com.jacqulin.gainly.core.data.util

import java.time.LocalDate
import javax.inject.Inject

internal class TimeProviderImpl @Inject constructor() : TimeProvider {
    override fun now(): LocalDate = LocalDate.now()
}
