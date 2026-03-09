package com.revethq.core.api.mapper

import com.revethq.core.Organization
import com.revethq.core.dto.CreateOrganizationRequest
import com.revethq.core.dto.OrganizationDTO
import com.revethq.core.dto.UpdateOrganizationRequest

object OrganizationDTOMapper {
    fun toDTO(domain: Organization): OrganizationDTO =
        OrganizationDTO(
            id = domain.id,
            uuid = domain.uuid,
            name = domain.name,
            description = domain.description,
            address = domain.contactInfo.address,
            city = domain.contactInfo.city,
            state = domain.contactInfo.state,
            zipCode = domain.contactInfo.zipCode,
            country = domain.contactInfo.country,
            phone = domain.contactInfo.phone,
            fax = domain.contactInfo.fax,
            website = domain.contactInfo.website,
            locale = domain.locale,
            timezone = domain.timezone,
            bucketId = domain.bucketId,
            isActive = domain.isActive,
        )

    fun toContactInfo(request: CreateOrganizationRequest): Organization.ContactInfo =
        Organization.ContactInfo(
            address = request.address,
            city = request.city,
            state = request.state,
            zipCode = request.zipCode,
            country = request.country,
            phone = request.phone,
            fax = request.fax,
            website = request.website,
        )

    fun toContactInfo(request: UpdateOrganizationRequest): Organization.ContactInfo? {
        if (listOf(
                request.address,
                request.city,
                request.state,
                request.zipCode,
                request.country,
                request.phone,
                request.fax,
                request.website,
            ).all { it == null }
        ) {
            return null
        }

        return Organization.ContactInfo(
            address = request.address,
            city = request.city,
            state = request.state,
            zipCode = request.zipCode,
            country = request.country,
            phone = request.phone,
            fax = request.fax,
            website = request.website,
        )
    }
}
