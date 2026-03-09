package com.revethq.core.api.mapper

import com.revethq.core.Project
import com.revethq.core.dto.ProjectDTO

object ProjectDTOMapper {
    fun toDTO(domain: Project): ProjectDTO =
        ProjectDTO(
            id = domain.id,
            uuid = domain.uuid,
            name = domain.name,
            description = domain.description,
            organizationId = domain.organizationId,
            clientIds = domain.clientIds,
            tags = domain.tags,
            isActive = domain.isActive,
            createdAt = domain.timestamps.createdAt,
            modifiedAt = domain.timestamps.modifiedAt,
        )
}
