package com.revethq.core.repository.mapper

import com.revethq.core.TaggedItem
import com.revethq.core.repository.entity.TaggedItemEntity

object TaggedItemMapper {
    fun toDomain(entity: TaggedItemEntity): TaggedItem =
        TaggedItem(
            id = entity.id,
            tagId = entity.tag?.id ?: throw IllegalStateException("TaggedItemEntity has no tag"),
            resourceUrn = entity.resourceUrn,
        )
}
