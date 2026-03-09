package com.revethq.core

data class TaggedItem(
    val id: Long?,
    val tagId: Int,
    val resourceUrn: String,
) {
    companion object {
        fun create(
            tagId: Int,
            resourceUrn: String,
        ): TaggedItem =
            TaggedItem(
                id = null,
                tagId = tagId,
                resourceUrn = resourceUrn,
            )
    }

    fun isNew(): Boolean = id == null
}
