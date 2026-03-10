package com.samsung.uni4_3.domain.repository

import com.samsung.uni4_3.domain.model.GithubRepo

interface GithubRepoRepository {
    fun getRepos(): List<GithubRepo>
}