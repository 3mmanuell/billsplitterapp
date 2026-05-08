package com.example.billsplitterapp.utils

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

class ReceiptScanner(private val context: Context) {
    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    fun scanReceipt(uri: Uri, onSuccess: (Double?) -> Unit, onFailure: (Exception) -> Unit) {
        try {
            val image = InputImage.fromFilePath(context, uri)
            recognizer.process(image)
                .addOnSuccessListener { visionText ->
                    val amount = extractTotalAmount(visionText.text)
                    onSuccess(amount)
                }
                .addOnFailureListener { e ->
                    onFailure(e)
                }
        } catch (e: Exception) {
            onFailure(e)
        }
    }

    private fun extractTotalAmount(text: String): Double? {
        // Basic regex to find patterns like "Total: 123.45" or "TOTAL 123.45"
        val lines = text.split("\n")
        var maxAmount = 0.0
        
        // Regex for currency amounts
        val amountRegex = Regex("""\d+(\.\d{2})?""")

        for (line in lines) {
            if (line.contains("total", ignoreCase = true)) {
                val match = amountRegex.find(line)
                if (match != null) {
                    val value = match.value.toDoubleOrNull()
                    if (value != null && value > maxAmount) {
                        maxAmount = value
                    }
                }
            }
        }
        
        // If "total" keyword didn't work, let's look for the largest number in the receipt
        if (maxAmount == 0.0) {
            val allMatches = amountRegex.findAll(text)
            for (match in allMatches) {
                val value = match.value.toDoubleOrNull()
                if (value != null && value > maxAmount) {
                    maxAmount = value
                }
            }
        }

        return if (maxAmount > 0) maxAmount else null
    }
}
