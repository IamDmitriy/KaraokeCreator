package com.easyapps.currencyConverter.core.common.models

enum class TimeUnit(val order: Int) {
    MILLISECOND(order = 0),
    SECOND(order = 1),
    MINUTE(order = 2),
    HOUR(order = 3),
    DAY(order = 4),
    WEEK(order = 5),
    MONTH(order = 6),
    YEAR(order = 7);

    fun lessOrEquals(other: TimeUnit): Boolean {
        return order <= other.order
    }

    companion object {
        fun getTimeUnitList(from: TimeUnit, to: TimeUnit, amount: Int?): List<TimeUnit> {
            val timeUnits = entries
                .filter { it.order in from.order..to.order }
                .sortedByDescending { it.order }
            amount ?: return timeUnits
            return timeUnits.take(n = amount)
        }
    }
}