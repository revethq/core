package com.revethq.core.repository

import com.revethq.core.Tag
import com.revethq.core.repository.entity.TagEntity
import com.revethq.core.repository.entity.TaggedItemEntity
import com.revethq.core.repository.mapper.TagMapper
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional

interface TaggedItemRepository {
    fun addTagToResource(
        tagId: Int,
        resourceUrn: String,
    )

    fun removeTagFromResource(
        tagId: Int,
        resourceUrn: String,
    ): Boolean

    fun findTagsByResource(resourceUrn: String): List<Tag>

    fun deleteByTagId(tagId: Int)
}

@ApplicationScoped
class TaggedItemRepositoryImpl : TaggedItemRepository {
    @Transactional
    override fun addTagToResource(
        tagId: Int,
        resourceUrn: String,
    ) {
        val existing =
            TaggedItemEntity
                .find("tag.id = ?1 and resourceUrn = ?2", tagId, resourceUrn)
                .firstResult()

        if (existing == null) {
            val tagEntity =
                TagEntity.find("id = ?1", tagId).firstResult()
                    ?: throw IllegalArgumentException("Tag with id $tagId not found")

            TaggedItemEntity()
                .apply {
                    this.tag = tagEntity
                    this.resourceUrn = resourceUrn
                }.persist()
        }
    }

    @Transactional
    override fun removeTagFromResource(
        tagId: Int,
        resourceUrn: String,
    ): Boolean = TaggedItemEntity.delete("tag.id = ?1 and resourceUrn = ?2", tagId, resourceUrn) > 0

    override fun findTagsByResource(resourceUrn: String): List<Tag> =
        TaggedItemEntity
            .list("resourceUrn = ?1", resourceUrn)
            .mapNotNull { it.tag?.let { tag -> TagMapper.toDomain(tag) } }

    @Transactional
    override fun deleteByTagId(tagId: Int) {
        TaggedItemEntity.delete("tag.id = ?1", tagId)
    }
}
