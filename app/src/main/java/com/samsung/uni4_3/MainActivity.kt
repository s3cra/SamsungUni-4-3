package com.samsung.uni4_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import com.samsung.uni4_3.ui.theme.Samsunguni43Theme
import com.samsung.uni4_3.ui.vm.SearchViewModel
import com.samsung.uni4_3.util.Injections

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val inj = Injections.get(this)
        val viewModel = SearchViewModel(inj!!.useCase)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Samsunguni43Theme {
                Screen(viewModel)
            }
        }
    }
}


@Composable
fun Screen(vm: SearchViewModel){
    val query by vm.query.collectAsState()
    val results by vm.results.collectAsState()
    var textField by remember { mutableStateOf(TextFieldValue(query)) }

    Column {
        OutlinedTextField(
            value = textField,
            onValueChange = {
                textField = it
                vm.onQueryChange(it.text)
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {Text("Искать тут")}
        )
        LazyColumn {
            items(results) {
                Card {
                    Column {
                        Row {
                            Text("${it.id} - ${it.fullName}")
                            Text("Stargazers count: ${it.stargazersCount}")
                        }
                        Text(it.decription)
                        Text("Language: ${it.language}")
                    }
                }
            }
        }
    }
}