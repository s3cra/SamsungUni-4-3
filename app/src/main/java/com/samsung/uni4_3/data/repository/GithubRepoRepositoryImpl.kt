package com.samsung.uni4_3.data.repository

import android.content.Context
import com.samsung.uni4_3.data.dto.GithubRepoDTO
import com.samsung.uni4_3.domain.model.GithubRepo
import com.samsung.uni4_3.domain.repository.GithubRepoRepository
import kotlinx.serialization.json.Json

class GithubRepoRepositoryImpl(val context: Context) : GithubRepoRepository {
    override fun getRepos(): List<GithubRepo> {
        val source = context.assets.open("repos.json").bufferedReader().readText()
        val content = Json.decodeFromString<List<GithubRepoDTO>>(source)
        return content.map { GithubRepo(it.id,it.full_name,it.description,it.stargazers_count,it.language) }
    }
}