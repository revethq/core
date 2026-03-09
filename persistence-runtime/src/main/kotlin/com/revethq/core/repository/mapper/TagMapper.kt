package com.revethq.core.repository.mapper

import com.revethq.core.Tag
import com.revethq.core.repository.entity.TagEntity

object TagMapper {
    fun toDomain(entity: TagEntity): Tag =
        Tag(
            id = entity.id,
            name = entity.name,
            slug = entity.slug,
            organizationId = entity.organizationId,
        )

    fun toEntity(domain: Tag): TagEntity =
        TagEntity().apply {
            domain.id?.let { this.id = it }
            this.name = domain.name
            this.slug = domain.slug
            this.organizationId = domain.organizationId
        }

    fun updateEntity(
        entity: TagEntity,
        domain: Tag,
    ): TagEntity {
        entity.apply {
            name = domain.name
            slug = domain.slug
        }
        return entity
    }
}
