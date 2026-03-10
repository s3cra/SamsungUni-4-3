package com.samsung.uni4_3.ui.vm

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samsung.uni4_3.domain.model.GithubRepo
import com.samsung.uni4_3.domain.usecase.GetReposUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.collections.emptyList
import com.samsung.uni4_3.util.debounce
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class SearchViewModel(private val getReposUseCase: GetReposUseCase) : ViewModel() {
    private val items = mutableStateOf(listOf<GithubRepo>())
    init {
        loadRepos()
    }
    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()
    var results: StateFlow<List<GithubRepo>> = MutableStateFlow(items.value)

    val search = viewModelScope.debounce(300L){
                results =
                    query.distinctUntilChanged{ old, new ->
                        old.trim() == new.trim()
                    }.map {
                        if (it.isEmpty()) emptyList()
                        else items.value.filter { it ->
                            it.id.toString() == query.value.trim() ||
                                    it.fullName.contains(query.value, ignoreCase = true) ||
                                    it.decription.contains(query.value, ignoreCase = true) ||
                                    it.language == query.value.trim()
                        }
                    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())
            }

    fun onQueryChange(newVal: String){
        _query.value = newVal
        search()
    }



    fun loadRepos(){
        viewModelScope.launch {
            runCatching {
                getReposUseCase()
            }.onSuccess { repos ->
                items.value = repos
            }.onFailure { error ->
                Log.e("SearchViewModel", "Error loading repos", error)
            }
        }
    }
}