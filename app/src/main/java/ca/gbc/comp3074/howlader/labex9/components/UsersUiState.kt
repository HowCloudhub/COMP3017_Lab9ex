package ca.gbc.comp3074.howlader.labex9.components

import android.os.Message
import ca.gbc.comp3074.howlader.labex9.model.User

sealed interface UsersUiState {
    data object Loading : UsersUiState
    data class Success(val users: List<User>): UsersUiState
    data class Error(val message: String): UsersUiState

}