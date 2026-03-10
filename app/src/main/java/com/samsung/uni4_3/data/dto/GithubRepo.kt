package com.samsung.uni4_3.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class GithubRepoDTO(val id: Long,
                      val full_name: String,
    val description: String,
    val stargazers_count: Int,
    val language: String)