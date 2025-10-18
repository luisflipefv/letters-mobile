package com.luisf.letters.data

data class CorrectionResponse(
    val score: Double,
    val feedback: String,
    val grammarMistakes: List<String>
)
