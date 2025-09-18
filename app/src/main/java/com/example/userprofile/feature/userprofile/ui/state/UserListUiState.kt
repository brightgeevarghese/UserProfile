package com.example.userprofile.feature.userprofile.ui.state

import com.example.userprofile.feature.userprofile.data.remote.dto.response.UserResponseDto

data class UserListUiState(
    val isLoading: Boolean = false,
    val users: List<UserResponseDto> = emptyList(),
    val error: String? = null
)