package com.jvanev.android.carmate.data.repository.impl

import android.graphics.BitmapFactory
import androidx.compose.ui.graphics.asImageBitmap
import com.jvanev.android.carmate.data.model.IdentifiableCaptcha
import com.jvanev.android.carmate.data.model.InsuranceCheckResult
import com.jvanev.android.carmate.data.repository.InsuranceRepository
import com.jvanev.android.carmate.data.source.network.service.InsuranceService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class InsuranceRepositoryImpl @Inject constructor(
    private val insuranceService: InsuranceService,
) : InsuranceRepository {
    private val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    private val idCharactersRange = ('a'..'z') + ('0'..'9')

    override suspend fun getCaptchaImage(): IdentifiableCaptcha {
        val id = generateId()
        val bytes = insuranceService.fetchCaptchaImage(id).body()?.bytes()
        val captchaImage = BitmapFactory.decodeByteArray(bytes, 0, bytes!!.size).asImageBitmap()

        return IdentifiableCaptcha(id = id, captchaImage = captchaImage)
    }

    private fun generateId(): String {
        return (1..40)
            .map { idCharactersRange.random() }
            .joinToString("")
    }

    override suspend fun checkInsurance(
        licensePlate: String,
        captchaCode: String,
        captchaId: String,
    ): InsuranceCheckResult {
        val dateTimeNow = LocalDateTime.now()
        val date = dateTimeNow.format(dateFormatter)
        val time = dateTimeNow.format(timeFormatter)
        val response = insuranceService.checkInsurance(
            date = date,
            datepickertime = time,
            captchaCode = captchaCode,
            captchaId = captchaId,
            dkn = licensePlate,
        ).body()?.string() ?: throw Exception("Remote endpoint returned an empty body")

        return getInsuranceCheckResult(licensePlate, response)
    }

    private suspend fun getInsuranceCheckResult(
        licensePlate: String,
        html: String,
    ): InsuranceCheckResult {
        return withContext(Dispatchers.Default) {
            val document = Jsoup.parse(html)
            val hasAttentionIcon = document.select("img").any {
                it.attr("src").contains("attention.png")
            }

            if (hasAttentionIcon) {
                parseFailure(document)
            } else {
                parseSuccess(licensePlate, document)
            }
        }
    }

    private fun parseSuccess(
        licensePlate: String,
        document: Document,
    ): InsuranceCheckResult.Success {
        val table = document.selectFirst("table.success-results")?.select("tbody")
            ?: throw Exception("Cannot find the success table")
        val tableData = table.select("tr").let { elements ->
            if (elements.size < 2) {
                throw Exception("Cannot find the second table row of the success table")
            }

            elements[1].select("td").also { dataTags ->
                if (dataTags.size < 3) {
                    throw Exception("Insufficient amount of table data in the success table")
                }
            }
        }
        val insuranceCompany = tableData[0].selectFirst("a")?.ownText()
            ?: throw Exception("Cannot find the insurance company data")
        val validFrom = tableData[1].ownText()
        val validTo = tableData[2].ownText()

        return InsuranceCheckResult.Success(
            licensePlate = licensePlate,
            insuranceCompany = insuranceCompany,
            validFrom = validFrom,
            validTo = validTo,
        )
    }

    private fun parseFailure(document: Document): InsuranceCheckResult.Failure {
        val heading = document.selectFirst("h6")
            ?: throw Exception("Cannot find the failure message heading")
        val failureMessage = heading.selectFirst("span")?.ownText() ?: heading.ownText()

        return InsuranceCheckResult.Failure(failureMessage)
    }
}
