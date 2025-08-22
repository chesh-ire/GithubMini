package com.example.githubsearch.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.example.githubsearch.data.model.Repo


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(vm: HomeViewModel) {
    val state by vm.state.collectAsState()
    var text by remember { mutableStateOf("android") }


    Scaffold(topBar = {
        TopAppBar(title = { Text("GitHub Repo Explorer") })
    }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Search query") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            Button(onClick = { vm.search(text) }) {
                Text("Search")
            }
            Spacer(Modifier.height(16.dp))


            when (val s = state) {
                UiState.Idle -> Text("Type a query and tap Search")
                UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Text("Error: ${s.message}", color = MaterialTheme.colorScheme.error)
                is UiState.Success -> RepoList(s.data)
            }
        }
    }
}


@Composable
private fun RepoList(items: List<Repo>) {
    val uriHandler = LocalUriHandler.current
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(items) { repo ->
            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
                    .clickable { uriHandler.openUri(repo.htmlUrl) }
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(repo.fullName, style = MaterialTheme.typography.titleMedium)
                    repo.description?.let {
                        Spacer(Modifier.height(4.dp))
                        Text(it, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text("★ ${repo.stars} ${repo.language ?: "—"}", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}