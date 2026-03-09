## ADDED Requirements

### Requirement: Organization Domain Model
The system SHALL provide an `Organization` data class representing a business entity with identity (`id`, `uuid`), name, description, contact information, locale, timezone, bucket reference, and active status.

#### Scenario: Create a new organization
- **WHEN** `Organization.create(name = "Acme Corp")` is called
- **THEN** a new Organization is returned with a generated UUID, `isActive = true`, `removedAt = null`, and default locale `"en"` and timezone `"UTC"`

#### Scenario: Update an organization
- **WHEN** `update(name = "New Name")` is called on an existing Organization
- **THEN** a copy is returned with the updated name and all other fields unchanged

#### Scenario: Deactivate an organization
- **WHEN** `deactivate()` is called on an active Organization
- **THEN** a copy is returned with `isActive = false` and `removedAt` set to the current timestamp

#### Scenario: Check if organization is new
- **WHEN** `isNew()` is called on an Organization with `id = null`
- **THEN** it returns `true`

### Requirement: Organization ContactInfo Value Object
The system SHALL provide a `ContactInfo` nested data class within Organization containing address, city, state, zipCode, country, phone, fax, and website fields, all nullable.

#### Scenario: Default contact info
- **WHEN** an Organization is created without explicit contact info
- **THEN** a ContactInfo with all null fields is used

### Requirement: Organization Persistence
The system SHALL provide a Panache entity (`OrganizationEntity`) mapped to `revet_organizations` table, a repository interface (`OrganizationRepository`) with CRUD operations, and a mapper to convert between entity and domain model.

#### Scenario: Persist a new organization
- **WHEN** `save(organization)` is called with an organization where `isNew()` is true
- **THEN** the organization is persisted and a domain model with the generated `id` is returned

#### Scenario: Find organization by UUID
- **WHEN** `findByUuid(uuid)` is called
- **THEN** the matching organization domain model is returned, or null if not found

#### Scenario: Soft delete an organization
- **WHEN** `delete(id)` is called
- **THEN** the organization's `isActive` is set to false and `removedAt` is set to current timestamp

### Requirement: Organization DTOs
The system SHALL provide `OrganizationDTO`, `CreateOrganizationRequest`, and `UpdateOrganizationRequest` data classes for API serialization, and an `OrganizationDTOMapper` to convert between domain models and DTOs.

#### Scenario: Map domain to response DTO
- **WHEN** `OrganizationDTOMapper.toDTO(organization)` is called
- **THEN** an OrganizationDTO is returned with contact info fields flattened to top level
