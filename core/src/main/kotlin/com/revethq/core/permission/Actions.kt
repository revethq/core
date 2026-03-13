package com.revethq.core.permission

/**
 * Permission actions for the Core service.
 *
 * Actions follow the format: {service}:{action}
 * Service name: "core"
 */
object Actions {
    const val SERVICE = "core"

    // ============================================================
    // Organization Actions
    // ============================================================
    object Organization {
        const val LIST = "$SERVICE:ListOrganizations"
        const val GET = "$SERVICE:GetOrganization"
        const val CREATE = "$SERVICE:CreateOrganization"
        const val UPDATE = "$SERVICE:UpdateOrganization"
        const val DELETE = "$SERVICE:DeleteOrganization"

        val ALL = listOf(LIST, GET, CREATE, UPDATE, DELETE)
        val READ_ONLY = listOf(LIST, GET)
        val WRITE = listOf(CREATE, UPDATE)
    }

    // ============================================================
    // Project Actions
    // ============================================================
    object Project {
        const val LIST = "$SERVICE:ListProjects"
        const val GET = "$SERVICE:GetProject"
        const val CREATE = "$SERVICE:CreateProject"
        const val UPDATE = "$SERVICE:UpdateProject"
        const val DELETE = "$SERVICE:DeleteProject"

        val ALL = listOf(LIST, GET, CREATE, UPDATE, DELETE)
        val READ_ONLY = listOf(LIST, GET)
        val WRITE = listOf(CREATE, UPDATE)
    }

    /**
     * Wildcard action that matches all actions in the Core service.
     */
    const val ALL_ACTIONS = "$SERVICE:*"

    /**
     * Global wildcard that matches all actions across all services.
     */
    const val GLOBAL_WILDCARD = "*"
}
