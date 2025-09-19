package com.example.userprofile.feature.userprofile.data.repository

import android.util.Log
import com.example.userprofile.feature.userprofile.data.remote.api.UserApiService
import com.example.userprofile.feature.userprofile.data.remote.dto.request.UserRequestDto
import com.example.userprofile.feature.userprofile.data.remote.dto.response.UserResponseDto
import com.example.userprofile.feature.userprofile.domain.repository.UserRepository

class UserRepositoryImpl(val userApiService: UserApiService) : UserRepository {
    override suspend fun createUser(userRequestDto: UserRequestDto): UserResponseDto {
        return try {
            userApiService.createUser(userRequestDto)
        } catch (e: Exception) {
            Log.e("UserRepositoryImpl", "createUser: ${e.message}")
            throw e
        }
    }
    override suspend fun getUsers(): List<UserResponseDto> = userApiService.getUsers()
}