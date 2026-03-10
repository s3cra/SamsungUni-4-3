package com.samsung.uni4_3.util

import android.content.Context
import com.samsung.uni4_3.data.repository.GithubRepoRepositoryImpl
import com.samsung.uni4_3.domain.repository.GithubRepoRepository
import com.samsung.uni4_3.domain.usecase.GetReposUseCase

class Injections {

    var repository: GithubRepoRepository
    var useCase: GetReposUseCase


    private constructor(context: Context){
        repository = GithubRepoRepositoryImpl(context)
        useCase = GetReposUseCase(repository)
    }

    companion object{
        var instance: Injections? = null
        fun get(context: Context) =
            when(instance) {
                null -> {
                    instance = Injections(context)
                    instance
                }
                else -> instance
            }
    }


}