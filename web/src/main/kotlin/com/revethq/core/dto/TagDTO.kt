package com.revethq.core.dto

data class TagDTO(
    val id: Int?,
    val name: String,
    val slug: String,
    val organizationId: Long,
)

data class CreateTagRequest(
    val name: String,
    val slug: String? = null,
)

data class UpdateTagRequest(
    val name: String? = null,
    val slug: String? = null,
)
