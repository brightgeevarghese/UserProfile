package com.example.userprofile.feature.userprofile.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userprofile.feature.userprofile.data.remote.dto.request.ProfileRequestDto
import com.example.userprofile.feature.userprofile.data.remote.dto.request.UserRequestDto
import com.example.userprofile.feature.userprofile.domain.repository.UserRepository
import com.example.userprofile.feature.userprofile.ui.state.CreateUserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateUserViewModel(
    val userRepository: UserRepository
): ViewModel() {
    private val _createUserUiState = MutableStateFlow(CreateUserUiState(isLoading = false))
    val createUserUiState = _createUserUiState.asStateFlow()

    fun createUser(
        username: String,
        password: String,
        firstName: String,
        lastName: String,
        dateOfBirth: String,
        email: String,
        bio: String,
        phoneNumber: String
    ) {
        viewModelScope.launch {
            _createUserUiState.update { it.copy(isLoading = true) }
            runCatching {
                userRepository.createUser(
                    userRequestDto = UserRequestDto(
                        username = username,
                        password = password,
                        profileRequestDto = ProfileRequestDto(
                            firstName = firstName,
                            lastName = lastName,
                            dateOfBirth = dateOfBirth,
                            email = email,
                            bio = bio,
                            phoneNumber = phoneNumber
                        )
                    )
                )
            }.onSuccess { userResponseDto->
                _createUserUiState.update { it.copy(isLoading = false, userResponseDto = userResponseDto, error = null) }
            }.onFailure { error->
                _createUserUiState.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }
    fun resetCreateUserUiState() {
        _createUserUiState.update { CreateUserUiState.Empty }
    }
}