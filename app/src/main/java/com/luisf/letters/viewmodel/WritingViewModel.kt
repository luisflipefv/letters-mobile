package com.luisf.letters.viewmodel

import android.adservices.topics.Topic
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luisf.letters.data.CorrectionRequest
import com.luisf.letters.data.network.RetroFitInstance
import kotlinx.coroutines.launch

class WritingViewModel: ViewModel() {
    fun submmitForCorrection(topic: String, essayText: String){

        viewModelScope.launch {
            try {
                val request = CorrectionRequest(topic, essayText)
                val response = RetroFitInstance.apiService.getCorrection(request)

                Log.d("API_SUCCESS", "Correção recebida: $response")
            } catch (e: Exception){
                Log.e("API_ERROR", "Falha na chamada: ${e.message}")
            }
        }
    }
}