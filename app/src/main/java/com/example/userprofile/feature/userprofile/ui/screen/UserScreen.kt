package com.example.userprofile.feature.userprofile.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.userprofile.core.network.ApiProvider
import com.example.userprofile.feature.userprofile.data.repository.UserRepositoryImpl
import com.example.userprofile.feature.userprofile.ui.viewmodel.CreateUserViewModel
import com.example.userprofile.feature.userprofile.ui.viewmodel.UserListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(modifier: Modifier = Modifier) {
    val userApiService = remember { ApiProvider.userApiService }
    val userListViewModel: UserListViewModel = viewModel{
        UserListViewModel(UserRepositoryImpl(userApiService))
    }
    val createUserViewModel: CreateUserViewModel = viewModel{
        CreateUserViewModel(UserRepositoryImpl(userApiService))
    }
    val userListUiState by userListViewModel.users.collectAsStateWithLifecycle()
    var showDialog by remember { mutableStateOf(false) }
    val createUserUiState by createUserViewModel.createUserUiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LaunchedEffect(key1 = createUserUiState.userResponseDto) {
        if (createUserUiState.userResponseDto != null) {
            showDialog = false
            userListViewModel.fetchUsers()
            Toast.makeText(context, "User created successfully", Toast.LENGTH_SHORT).show()
            createUserViewModel.resetCreateUserUiState()
        }
    }
    LaunchedEffect(key1 = createUserUiState.error) {
        if (createUserUiState.error != null) {
            Toast.makeText(context, createUserUiState.error, Toast.LENGTH_SHORT).show()
            createUserViewModel.resetCreateUserUiState()
        }
    }
    LaunchedEffect(key1 = createUserUiState.isLoading) {
        if (createUserUiState.isLoading) {
            Toast.makeText(context, "Loading...", Toast.LENGTH_SHORT).show()
        }
    }
//    viewModel.fetchUsers()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User List") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog = true
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { innerPadding ->
        LazyColumn (
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when {
                userListUiState.isLoading -> {
                    item { LinearProgressIndicator() }
                }
                userListUiState.error != null -> {
                    item { Text(userListUiState.error!!) }
                }
                userListUiState.users.isEmpty() -> {
                    item { Text("No users") }
                }
                else -> {
                    items(userListUiState.users) { user ->
                        Card(
                            modifier = modifier.fillMaxWidth()
                        ) {
                            Column {
                                Text(user.username)
                                Text(
                                    """
                                        ${user.profile.firstName} ${user.profile.lastName} 
                                        ${user.profile.bio}
                                    """.trimIndent()
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
        if (showDialog) {
            BasicAlertDialog(
                onDismissRequest = { showDialog = false }
            ){
                Surface (
                    modifier = Modifier.wrapContentWidth().wrapContentHeight(),
                    shape = MaterialTheme.shapes.large,
                    tonalElevation = AlertDialogDefaults.TonalElevation
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        var username by remember { mutableStateOf("") }
                        var password by remember { mutableStateOf("") }
                        var firstName by remember { mutableStateOf("") }
                        var lastName by remember { mutableStateOf("") }
                        var dateOfBirth by remember { mutableStateOf("") }
                        var email by remember { mutableStateOf("") }
                        var phoneNumber by remember { mutableStateOf("") }
                        var bio by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Username") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Password") },
                            modifier = Modifier.fillMaxWidth(),
//                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            visualTransformation = PasswordVisualTransformation()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = firstName,
                            onValueChange = { firstName = it },
                            label = { Text("First Name") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = lastName,
                            onValueChange = { lastName = it },
                            label = { Text("Last Name") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = dateOfBirth,
                            onValueChange = { dateOfBirth = it },
                            label = { Text("Date of Birth") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = { phoneNumber = it },
                            label = { Text("Phone Number") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = bio,
                            onValueChange = { bio = it },
                            label = { Text("Bio") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Row {
                            TextButton(onClick = { showDialog = false }) {
                                Text("Cancel")
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            TextButton(
                                onClick = {
                                    //call create User logic
                                    createUserViewModel.createUser(
                                        username = username,
                                        password = password,
                                        firstName = firstName,
                                        lastName = lastName,
                                        dateOfBirth = dateOfBirth,
                                        email = email,
                                        phoneNumber = phoneNumber,
                                        bio = bio
                                    )
                                }
                            ) {
                                Text("Add")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AddUser(state: Boolean, modifier: Modifier = Modifier) {
    
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun UserScreenPreview() {
    UserScreen()
}