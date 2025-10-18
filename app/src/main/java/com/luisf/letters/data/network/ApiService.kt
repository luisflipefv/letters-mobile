package com.luisf.letters.data.network

import com.luisf.letters.data.CorrectionRequest
import com.luisf.letters.data.CorrectionResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("corrigir-redacao")
    suspend fun getCorrection(
        @Body request: CorrectionRequest
    ): CorrectionResponse
}