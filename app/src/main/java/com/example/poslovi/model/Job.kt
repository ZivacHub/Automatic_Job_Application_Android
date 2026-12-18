package com.example.poslovi.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Job(
    val id: Int,
    val title: String,
    val employer: String,
    val city: String,
    val payText: String,
    val travelMinutes: Int,
    val score: Int,
    val channel: JobChannel,
    val description: String,
    val reasons: List<String>,
    val email: String?,
    val phone: String?,
    val originalUrl: String?,
    var isApplied: MutableState<Boolean> = mutableStateOf(false)
)
