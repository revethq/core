package com.revethq.core.repository.mapper

import com.revethq.core.Project
import com.revethq.core.repository.entity.ProjectEntity

object ProjectMapper {
    fun toDomain(entity: ProjectEntity): Project =
        Project(
            id = entity.id,
            uuid = entity.uuid,
            name = entity.name,
            description = entity.description,
            organizationId =
                entity.organization?.id
                    ?: throw IllegalStateException("Project must have an organization"),
            clientIds = entity.clientIds.toSet(),
            tags = entity.tags.toSet(),
            isActive = entity.isActive,
            timestamps =
                Project.Timestamps(
                    createdAt = entity.createdAt,
                    modifiedAt = entity.modifiedAt,
                    removedAt = entity.removedAt,
                ),
        )

    fun toEntity(domain: Project): ProjectEntity =
        ProjectEntity().apply {
            domain.id?.let { this.id = it }
            this.uuid = domain.uuid
            this.name = domain.name
            this.description = domain.description
            this.isActive = domain.isActive
            this.createdAt = domain.timestamps.createdAt
            this.modifiedAt = domain.timestamps.modifiedAt
            this.removedAt = domain.timestamps.removedAt
            this.tags = domain.tags.toMutableSet()
        }

    fun updateEntity(
        entity: ProjectEntity,
        domain: Project,
    ): ProjectEntity {
        entity.apply {
            name = domain.name
            description = domain.description
            isActive = domain.isActive
            modifiedAt = domain.timestamps.modifiedAt
            removedAt = domain.timestamps.removedAt
            tags = domain.tags.toMutableSet()
        }
        return entity
    }
}
