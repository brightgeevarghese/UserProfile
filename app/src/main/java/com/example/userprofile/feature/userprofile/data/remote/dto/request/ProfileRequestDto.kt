package com.example.userprofile.feature.userprofile.data.remote.dto.request

data class ProfileRequestDto(
    val firstName: String,
    val lastName: String,
    val dateOfBirth: String,//yyyy-MM-dd
    val email: String,
    val phoneNumber: String,
    val bio: String
)
