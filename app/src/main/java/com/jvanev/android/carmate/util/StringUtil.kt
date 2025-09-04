package com.jvanev.android.carmate.util

/**
 * Returns the license plate with any Bulgarian letters replaced with their English equivalent.
 */
fun String.toEnglishLicensePlate(): String {
    val invalidCharacters = this.filter { it !in licensePlateCharacters }

    if (invalidCharacters.isNotEmpty()) {
        throw IllegalArgumentException("License plate '$this' contains invalid character(s)")
    }

    val sb = StringBuilder()

    for (char in this) {
        sb.append(char.toEnChar())
    }

    return sb.toString()
}

private fun Char.toEnChar(): Char {
    return bgToEnMap[this] ?: this
}

private val licensePlateCharacters = listOf(
    '0', '1',
    '2', '3',
    '4', '5',
    '6', '7',
    '8', '9',
    'А', 'A',
    'В', 'B',
    'С', 'C',
    'Е', 'E',
    'Н', 'H',
    'К', 'K',
    'М', 'M',
    'О', 'O',
    'Р', 'P',
    'Т', 'T',
    'Х', 'X',
    'У', 'Y',
)

private val bgToEnMap = mapOf(
    'А' to 'A',
    'В' to 'B',
    'С' to 'C',
    'Е' to 'E',
    'Н' to 'H',
    'К' to 'K',
    'М' to 'M',
    'О' to 'O',
    'Р' to 'P',
    'Т' to 'T',
    'Х' to 'X',
    'У' to 'Y',
)
