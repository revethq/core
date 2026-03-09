package com.revethq.core

data class Tag(
    val id: Int?,
    val name: String,
    val slug: String,
    val organizationId: Long,
) {
    companion object {
        fun create(
            name: String,
            organizationId: Long,
            slug: String? = null,
        ): Tag =
            Tag(
                id = null,
                name = name,
                slug = slug ?: name.lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-'),
                organizationId = organizationId,
            )
    }

    fun update(
        name: String? = null,
        slug: String? = null,
    ): Tag =
        this.copy(
            name = name ?: this.name,
            slug = slug ?: this.slug,
        )

    fun isNew(): Boolean = id == null
}
