package ca.gbc.comp3074.howlader.labex9.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ca.gbc.comp3074.howlader.labex9.api.RetrofitInstance
import ca.gbc.comp3074.howlader.labex9.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(
    onContactClick: (Int) -> Unit
){
    var uiState by remember {
        mutableStateOf<UsersUiState>(UsersUiState.Loading)
    }

    LaunchedEffect(Unit) {
        uiState = try{
            val users = RetrofitInstance.api.getUsers()
            UsersUiState.Success(users)

        }catch (e: Exception){
            UsersUiState.Error(e.message ?: "Unknown error")
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Contact List") }
            )
        }
    ) { paddingValues ->
        when (val state = uiState) {
            UsersUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UsersUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = state.message)
                }
            }

            is UsersUiState.Success ->{
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(paddingValues)
                ) {
                    items(
                        items  = state.users,
                        key = {it.id}
                    ){
                        user ->
                        ContactRow(
                            user = user,
                            onClick= {onContactClick(user.id)}
                        )

                    }

                }


            }



        }
    }

}


@Composable
fun ContactRow(user: User, onClick: () -> Unit) {
    ListItem(
        headlineContent = { Text(text = "☘ ${user.name}") },
        supportingContent = { Text(text = user.email) },
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    )
    HorizontalDivider()
}

