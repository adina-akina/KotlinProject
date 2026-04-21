package com.workshop.basics.entity

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class Patient(
    @SerialName("patient_id")
    val patientId: String = "",
    @SerialName("first_name")
    val firstName: String = "",
    @SerialName("last_name")
    val lastName: String = "",
    @SerialName("state")
    val state: String = "",
    @SerialName("profile_picture_url")
    val profilePictureUrl: String? = null,
    @SerialName("contact_email")
    val contactEmail: String = "",
    @SerialName("treatment_ids")
    val treatmentIds: List<String> = emptyList(),
    @SerialName("signed_up_at")
    val signedUpAt: String = "",
    @SerialName("preferences")
    val preferences: PatientPreferences? = null
)

@Serializable
data class PatientPreferences(
    @SerialName("language")
    val language: String = "",
    @SerialName("coach_sound")
    val coachSound: String? = null,
    @SerialName("coach_style")
    val coachStyle: String? = null,
    @SerialName("music")
    val music: String = "",
    @SerialName("repetition")
    val repetition: String = "",
    @SerialName("notifications")
    val notifications: PatientNotifications? = null
)

@Serializable
data class PatientNotifications(
    @SerialName("email")
    val email: EmailNotifications? = null,
    @SerialName("study_participation")
    val studyParticipation: Boolean = false
)

@Serializable
data class EmailNotifications(
    @SerialName("session_reminders")
    val sessionReminders: Boolean = false,
    @SerialName("session_completions")
    val sessionCompletions: Boolean = false,
    @SerialName("therapist_feedback")
    val therapistFeedback: Boolean = false,
    @SerialName("reminder_no_active")
    val reminderNoActive: Boolean = false,
    @SerialName("phase_change")
    val phaseChange: Boolean = false
)
