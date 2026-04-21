package com.workshop.basics.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.request.get
import io.ktor.client.request.bearerAuth
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import com.workshop.basics.entity.Patient
import com.workshop.basics.BuildConfig
import io.ktor.client.plugins.HttpRedirect
import io.ktor.client.statement.bodyAsText

class PatientApi {
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                useAlternativeNames = false
            })
        }
        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    println("KTOR_LOG: $message")
                }
            }
            level = LogLevel.ALL
        }
        // Redirects are enabled by default, but let's be explicit and ensure it's configured correctly
        install(HttpRedirect) {
            // checkRedirect = { true } // This was previously checkRedirects
        }
        defaultRequest {
            // Ensure we don't double the Bearer prefix if it's already in the config
            val token = BuildConfig.AUTH_TOKEN.removePrefix("Bearer ").trim()
            bearerAuth(token) 
        }
    }

    suspend fun getPatient(): Patient {
        println("KTOR_LOG: Executing GET request...")
        try {
            // Using the URL with a trailing slash to avoid 307 redirects from the server
            val response = httpClient.get("https://backend-dev.akina.cloud/patients/information/")
            println("KTOR_LOG: Response Status: ${response.status}")
            
            val rawText = response.bodyAsText()
            println("KTOR_LOG: RAW JSON PAYLOAD: $rawText")
            
            return response.body()
        } catch (t: Throwable) {
            println("KTOR_LOG: CRITICAL ERROR: ${t.message}")
            t.printStackTrace()
            throw t
        }
    }
}
