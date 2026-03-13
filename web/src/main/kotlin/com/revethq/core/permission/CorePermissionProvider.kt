package com.revethq.core.permission

import com.revethq.iam.permission.discovery.PermissionDeclaration
import com.revethq.iam.permission.discovery.PermissionManifest
import com.revethq.iam.permission.discovery.PermissionProvider
import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class CorePermissionProvider : PermissionProvider {
    override fun manifest() =
        PermissionManifest(
            service = Actions.SERVICE,
            permissions =
                listOf(
                    // Organization
                    PermissionDeclaration(
                        action = Actions.Organization.LIST,
                        description = "List all organizations",
                        resourceType = "urn:revet:core:{tenantId}:organization/*",
                    ),
                    PermissionDeclaration(
                        action = Actions.Organization.GET,
                        description = "Get an organization by ID",
                        resourceType = "urn:revet:core:{tenantId}:organization/{organizationId}",
                    ),
                    PermissionDeclaration(
                        action = Actions.Organization.CREATE,
                        description = "Create a new organization",
                        resourceType = "urn:revet:core:{tenantId}:organization/*",
                    ),
                    PermissionDeclaration(
                        action = Actions.Organization.UPDATE,
                        description = "Update an existing organization",
                        resourceType = "urn:revet:core:{tenantId}:organization/{organizationId}",
                    ),
                    PermissionDeclaration(
                        action = Actions.Organization.DELETE,
                        description = "Delete an organization",
                        resourceType = "urn:revet:core:{tenantId}:organization/{organizationId}",
                    ),
                    // Project
                    PermissionDeclaration(
                        action = Actions.Project.LIST,
                        description = "List all projects",
                        resourceType = "urn:revet:core:{tenantId}:project/*",
                    ),
                    PermissionDeclaration(
                        action = Actions.Project.GET,
                        description = "Get a project by ID",
                        resourceType = "urn:revet:core:{tenantId}:project/{projectId}",
                    ),
                    PermissionDeclaration(
                        action = Actions.Project.CREATE,
                        description = "Create a new project",
                        resourceType = "urn:revet:core:{tenantId}:project/*",
                    ),
                    PermissionDeclaration(
                        action = Actions.Project.UPDATE,
                        description = "Update an existing project",
                        resourceType = "urn:revet:core:{tenantId}:project/{projectId}",
                    ),
                    PermissionDeclaration(
                        action = Actions.Project.DELETE,
                        description = "Delete a project",
                        resourceType = "urn:revet:core:{tenantId}:project/{projectId}",
                    ),
                ),
        )
}
