package com.revethq.core.api.mapper

import com.revethq.core.Tag
import com.revethq.core.dto.TagDTO

object TagDTOMapper {
    fun toDTO(domain: Tag): TagDTO =
        TagDTO(
            id = domain.id,
            name = domain.name,
            slug = domain.slug,
            organizationId = domain.organizationId,
        )
}
