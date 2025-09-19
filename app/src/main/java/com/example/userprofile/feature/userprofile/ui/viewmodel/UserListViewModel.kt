package com.example.userprofile.feature.userprofile.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userprofile.feature.userprofile.domain.repository.UserRepository
import com.example.userprofile.feature.userprofile.ui.state.UserListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel for the UserList screen.
 *
 * This ViewModel is responsible for fetching and managing the list of users to be displayed on the screen.
 * It uses a [UserRepository] to fetch the user data and exposes the data to the UI through a [StateFlow] of [UserListUiState].
 *
 * @property userRepository The repository used to fetch user data.
 */
class UserListViewModel(val userRepository: UserRepository) : ViewModel() {
    private val _users = MutableStateFlow(UserListUiState(isLoading = false))
    val users = _users.asStateFlow()

    init {
        fetchUsers()
    }

    /**
     * Fetches the list of users from the repository and updates the UI state.
     *
     * This function launches a coroutine in the viewModelScope.
     * It first sets the isLoading state to true.
     * Then, it attempts to fetch users using `userRepository.getUsers()`.
     * - On success, it updates the UI state with isLoading set to false,
     *   the fetched user list, and a null error.
     * - On failure, it updates the UI state with isLoading set to false
     *   and the error message.
     */
    fun fetchUsers() {
        viewModelScope.launch {
            _users.update { it.copy(isLoading = true) }
            runCatching {
                userRepository.getUsers()
            }.onSuccess {userList->
                _users.update { it.copy(isLoading = false, users = userList, error = null) }
            }.onFailure {error->
                _users.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }
}