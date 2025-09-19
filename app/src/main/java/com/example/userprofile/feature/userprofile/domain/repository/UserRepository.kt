package com.example.userprofile.feature.userprofile.domain.repository

import com.example.userprofile.feature.userprofile.data.remote.dto.request.UserRequestDto
import com.example.userprofile.feature.userprofile.data.remote.dto.response.UserResponseDto

interface UserRepository {
    suspend fun createUser(userRequestDto: UserRequestDto): UserResponseDto
    suspend fun getUsers(): List<UserResponseDto>
}