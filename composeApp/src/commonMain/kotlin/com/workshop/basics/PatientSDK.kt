package com.workshop.basics

import com.workshop.basics.entity.Patient
import com.workshop.basics.network.PatientApi

class PatientSDK(val api: PatientApi) {
    
    @Throws(Exception::class)
    suspend fun getPatient(forceReload: Boolean): Patient {
        return api.getPatient()
    }
}
