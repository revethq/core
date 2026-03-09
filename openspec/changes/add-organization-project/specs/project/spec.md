## ADDED Requirements

### Requirement: Project Domain Model
The system SHALL provide a `Project` data class representing a scoped work context with identity (`id`, `uuid`), name, description, organization reference, client IDs, tags, active status, and timestamps.

#### Scenario: Create a new project
- **WHEN** `Project.create(name = "My Project", organizationId = 1)` is called
- **THEN** a new Project is returned with a generated UUID, `isActive = true`, empty client IDs and tags, and `createdAt`/`modifiedAt` set to the current timestamp

#### Scenario: Update a project
- **WHEN** `update(name = "New Name")` is called on an existing Project
- **THEN** a copy is returned with the updated name and `modifiedAt` advanced to the current timestamp

#### Scenario: Deactivate a project
- **WHEN** `deactivate()` is called on an active Project
- **THEN** a copy is returned with `isActive = false`, `modifiedAt` advanced, and `removedAt` set to the current date

#### Scenario: Add a client to a project
- **WHEN** `addClient(clientId)` is called
- **THEN** a copy is returned with the client UUID added to `clientIds` and `modifiedAt` advanced

#### Scenario: Remove a client from a project
- **WHEN** `removeClient(clientId)` is called
- **THEN** a copy is returned with the client UUID removed from `clientIds` and `modifiedAt` advanced

#### Scenario: Add a tag to a project
- **WHEN** `addTag("urgent")` is called
- **THEN** a copy is returned with `"urgent"` added to `tags` and `modifiedAt` advanced

#### Scenario: Remove a tag from a project
- **WHEN** `removeTag("urgent")` is called
- **THEN** a copy is returned with `"urgent"` removed from `tags` and `modifiedAt` advanced

#### Scenario: Check if project is new
- **WHEN** `isNew()` is called on a Project with `id = null`
- **THEN** it returns `true`

### Requirement: Project Timestamps Value Object
The system SHALL provide a `Timestamps` nested data class within Project containing `createdAt` (LocalDateTime), `modifiedAt` (LocalDateTime), and `removedAt` (LocalDate, nullable).

#### Scenario: Timestamps initialized on creation
- **WHEN** a Project is created via `Project.create()`
- **THEN** `createdAt` and `modifiedAt` are set to the same current timestamp and `removedAt` is null

### Requirement: Project Persistence
The system SHALL provide a Panache entity (`ProjectEntity`) mapped to `revet_projects` table with `@ManyToOne` to OrganizationEntity and `@ElementCollection` tables for client IDs and tags. A repository interface (`ProjectRepository`) SHALL support CRUD operations plus `findByOrganizationId`. A mapper SHALL convert between entity and domain model.

#### Scenario: Persist a new project
- **WHEN** `save(project)` is called with a project where `isNew()` is true
- **THEN** the project is persisted with its organization reference resolved and a domain model with the generated `id` is returned

#### Scenario: Find projects by organization
- **WHEN** `findByOrganizationId(orgId)` is called
- **THEN** all active projects belonging to that organization are returned

#### Scenario: Soft delete a project
- **WHEN** `delete(id)` is called
- **THEN** the project's `isActive` is set to false and `removedAt` is set to the current date

### Requirement: Project DTOs
The system SHALL provide `ProjectDTO`, `CreateProjectRequest`, `UpdateProjectRequest`, `AddClientRequest`, `RemoveClientRequest`, `AddTagRequest`, and `RemoveTagRequest` data classes for API serialization, and a `ProjectDTOMapper` to convert between domain models and DTOs.

#### Scenario: Map domain to response DTO
- **WHEN** `ProjectDTOMapper.toDTO(project)` is called
- **THEN** a ProjectDTO is returned with timestamps flattened to `createdAt` and `modifiedAt` fields
