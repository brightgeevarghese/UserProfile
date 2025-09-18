package com.example.userprofile.feature.userprofile.ui.state

import com.example.userprofile.feature.userprofile.data.remote.dto.request.UserRequestDto
import com.example.userprofile.feature.userprofile.data.remote.dto.response.UserResponseDto

data class CreateUserUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val userRequestDto: UserRequestDto? = null,
    val userResponseDto: UserResponseDto? = null
) {
    companion object {
        val Empty = CreateUserUiState()
    }
}
