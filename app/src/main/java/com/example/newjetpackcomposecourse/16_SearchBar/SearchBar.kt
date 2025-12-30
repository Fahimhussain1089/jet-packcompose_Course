package com.example.newjetpackcomposecourse.`16_SearchBar`

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults.InputField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newjetpackcomposecourse.`15_PulltoRefresh`.PulltoRefreshScreen

@Composable
fun SearchScreen(){

    val textFieldState = remember { TextFieldState() }
    var searchResults by remember { mutableStateOf(listOf<String>()) }

    val onSearch : (String) -> Unit = {query ->

        searchResults = listOf(
            "result 1 for $query",
            "result 2 for $query",
            "result 3 for $query"

        )
    }

    SimpleSearchBar(
        tetextFieldState = textFieldState,
        onSearch = onSearch,
        searchResults = searchResults
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleSearchBar(
    tetextFieldState: TextFieldState,
    onSearch: (String) -> Unit,
    searchResults: List<String>,
    modifier: Modifier = Modifier
){

    var expanded by rememberSaveable { mutableStateOf(false) }

    Box(
        modifier.fillMaxSize()
            .padding(16.dp)
            .semantics { isTraversalGroup = true }

    ){
        SearchBar(
            modifier = Modifier.align(Alignment.TopCenter)
                .semantics { isTraversalGroup = true },
            inputField = {
                InputField(
                    query = tetextFieldState.text.toString(),
                    onQueryChange = {newText->
                        tetextFieldState.edit {
                            replace(0, length, newText)
                        }
                    },
                    onSearch ={
                        onSearch(tetextFieldState.text.toString())
                        expanded = false
                    },
                    expanded = expanded,
                    onExpandedChange = {expanded = it},
                    placeholder = { Text("Search") }

                )
            }, expanded = expanded,
            onExpandedChange = {expanded = it}
        ) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                searchResults.forEach{result ->
                    ListItem(
                        headlineContent = { Text(result) },
                        modifier = Modifier.clickable {
                            tetextFieldState.edit {
                                replace(0, length, result)

                            }
                            expanded = false
                        }
                            .fillMaxWidth()
                    )
                }

            }
        }

    }

}


@Preview(showSystemUi = true)
@Composable
fun ExamplePreview4() {
  SearchScreen()
}




