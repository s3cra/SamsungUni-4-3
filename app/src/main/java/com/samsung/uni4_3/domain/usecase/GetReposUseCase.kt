package com.samsung.uni4_3.domain.usecase

import com.samsung.uni4_3.domain.model.GithubRepo
import com.samsung.uni4_3.domain.repository.GithubRepoRepository

class GetReposUseCase(private val repository: GithubRepoRepository) {
    operator fun invoke(): List<GithubRepo> = repository.getRepos()
}