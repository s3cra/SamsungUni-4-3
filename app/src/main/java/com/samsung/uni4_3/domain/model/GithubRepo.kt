package com.samsung.uni4_3.domain.model

data class GithubRepo(val id: Long,
                         val fullName: String,
                         val decription: String,
                         val stargazersCount: Int,
                         val language: String)