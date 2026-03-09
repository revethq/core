package com.revethq.core.repository

import com.revethq.core.Tag
import com.revethq.core.repository.entity.TagEntity
import com.revethq.core.repository.mapper.TagMapper
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional

interface TagRepository {
    fun findAll(): List<Tag>

    fun findById(id: Int): Tag?

    fun findByName(
        name: String,
        organizationId: Long,
    ): Tag?

    fun findBySlug(
        slug: String,
        organizationId: Long,
    ): Tag?

    fun findAllByOrganizationId(organizationId: Long): List<Tag>

    fun save(tag: Tag): Tag

    fun delete(id: Int): Boolean
}

@ApplicationScoped
class TagRepositoryImpl : TagRepository {
    override fun findAll(): List<Tag> = TagEntity.listAll().map { TagMapper.toDomain(it) }

    override fun findById(id: Int): Tag? = TagEntity.find("id = ?1", id).firstResult()?.let { TagMapper.toDomain(it) }

    override fun findByName(
        name: String,
        organizationId: Long,
    ): Tag? =
        TagEntity
            .find("name = ?1 and organizationId = ?2", name, organizationId)
            .firstResult()
            ?.let { TagMapper.toDomain(it) }

    override fun findBySlug(
        slug: String,
        organizationId: Long,
    ): Tag? =
        TagEntity
            .find("slug = ?1 and organizationId = ?2", slug, organizationId)
            .firstResult()
            ?.let { TagMapper.toDomain(it) }

    override fun findAllByOrganizationId(organizationId: Long): List<Tag> =
        TagEntity.list("organizationId = ?1", organizationId).map { TagMapper.toDomain(it) }

    @Transactional
    override fun save(tag: Tag): Tag {
        val entity =
            if (tag.isNew()) {
                TagMapper.toEntity(tag).also { it.persist() }
            } else {
                val existing =
                    TagEntity.find("id = ?1", tag.id!!).firstResult()
                        ?: throw IllegalArgumentException("Tag with id ${tag.id} not found")
                TagMapper.updateEntity(existing, tag)
            }
        return TagMapper.toDomain(entity)
    }

    @Transactional
    override fun delete(id: Int): Boolean = TagEntity.delete("id = ?1", id) > 0
}
