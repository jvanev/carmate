package com.jvanev.android.carmate.util

import org.junit.Assert
import org.junit.Test

class StringUtilTest {
    @Test
    fun onValidBulgarianCharsLicensePlate_ShouldReturnEnglishEquivalent() {
        val validInput = "СА1234КУ"

        Assert.assertEquals("CA1234KY", validInput.toEnglishLicensePlate())
    }

    @Test
    fun onValidEnglishCharsLicensePlate_ShouldReturnUnmodifiedString() {
        val validInput = "CA1234KY"

        Assert.assertEquals(validInput, validInput.toEnglishLicensePlate())
    }

    @Test
    fun onValidBulgarianCharacters_ShouldReturnEnglishEquivalents() {
        val validInput = "АВЕКМНОРСТУХ0123456789"

        Assert.assertEquals("ABEKMHOPCTYX0123456789", validInput.toEnglishLicensePlate())
    }

    @Test
    fun onInvalidLicensePlace_ShouldThrow() {
        val invalidInput = "CAQ123KY"

        Assert.assertThrows(IllegalArgumentException::class.java) {
            invalidInput.toEnglishLicensePlate()
        }
    }

    @Test
    fun onInvalidBulgarianCharacter_ShouldThrow() {
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Б".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Г".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Д".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ж".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "З".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "И".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Й".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Л".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "П".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ф".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ц".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ч".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ш".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Щ".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ъ".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ь".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Ю".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Я".toEnglishLicensePlate()
        }
    }

    @Test
    fun onInvalidEnglishCharacter_ShouldThrow() {
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "D".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "F".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "G".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "I".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "J".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "L".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "N".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Q".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "R".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "S".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "U".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "V".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "W".toEnglishLicensePlate()
        }
        Assert.assertThrows(IllegalArgumentException::class.java) {
            "Z".toEnglishLicensePlate()
        }
    }
}
