## ADDED Requirements

### Requirement: Tag Domain Model
The system SHALL provide a `Tag` data class with identity (`id`, `name`, `slug`), an `organizationId` reference, and factory/update methods following the same patterns as Organization and Project.

#### Scenario: Create a new tag
- **WHEN** `Tag.create(name = "urgent", organizationId = 1)` is called
- **THEN** a new Tag is returned with `id = null`, the given name, an auto-generated slug `"urgent"`, and the given organizationId

#### Scenario: Create a tag with explicit slug
- **WHEN** `Tag.create(name = "High Priority", slug = "high-priority", organizationId = 1)` is called
- **THEN** a new Tag is returned with slug `"high-priority"`

#### Scenario: Auto-generate slug from name
- **WHEN** `Tag.create(name = "My Tag Name", organizationId = 1)` is called without an explicit slug
- **THEN** the slug is generated as `"my-tag-name"` (lowercased, non-alphanumeric replaced with hyphens, trimmed)

#### Scenario: Update a tag
- **WHEN** `update(name = "New Name")` is called on an existing Tag
- **THEN** a copy is returned with the updated name and all other fields unchanged

#### Scenario: Check if tag is new
- **WHEN** `isNew()` is called on a Tag with `id = null`
- **THEN** it returns `true`

### Requirement: TaggedItem Domain Model
The system SHALL provide a `TaggedItem` data class that generically associates a tag with any entity via `tagId` and `resourceUrn` (a URN string identifying the tagged resource, e.g. `"urn:revet:core:1:project/42"`).

#### Scenario: Create a tagged item
- **WHEN** `TaggedItem.create(tagId = 1, resourceUrn = "urn:revet:documents:1:document/42")` is called
- **THEN** a new TaggedItem is returned with `id = null` and the given tagId and resourceUrn

#### Scenario: Check if tagged item is new
- **WHEN** `isNew()` is called on a TaggedItem with `id = null`
- **THEN** it returns `true`

### Requirement: Tag Persistence
The system SHALL provide a Panache entity (`TagEntity`) mapped to `revet_tags` table, a repository interface (`TagRepository`) with CRUD and lookup operations, and a mapper to convert between entity and domain model.

#### Scenario: Persist a new tag
- **WHEN** `save(tag)` is called with a tag where `isNew()` is true
- **THEN** the tag is persisted and a domain model with the generated `id` is returned

#### Scenario: Find tag by ID
- **WHEN** `findById(id)` is called
- **THEN** the matching tag domain model is returned, or null if not found

#### Scenario: Find tag by name within organization
- **WHEN** `findByName(name, organizationId)` is called
- **THEN** the matching tag for that organization is returned, or null if not found

#### Scenario: Find tag by slug within organization
- **WHEN** `findBySlug(slug, organizationId)` is called
- **THEN** the matching tag for that organization is returned, or null if not found

#### Scenario: Find all tags for an organization
- **WHEN** `findAllByOrganizationId(organizationId)` is called
- **THEN** all tags belonging to that organization are returned

#### Scenario: Delete a tag
- **WHEN** `delete(id)` is called
- **THEN** the tag is removed and `true` is returned, or `false` if not found

### Requirement: TaggedItem Persistence
The system SHALL provide a Panache entity (`TaggedItemEntity`) mapped to `revet_tagged_items` table, repository interface (`TaggedItemRepository`) with operations to associate/dissociate tags with resources, and a mapper to convert between entity and domain model.

#### Scenario: Add a tag to a resource
- **WHEN** `addTagToResource(tagId, resourceUrn)` is called
- **THEN** the association is persisted (idempotent — no duplicate if already exists)

#### Scenario: Remove a tag from a resource
- **WHEN** `removeTagFromResource(tagId, resourceUrn)` is called
- **THEN** the association is removed and `true` is returned, or `false` if not found

#### Scenario: Find tags for a resource
- **WHEN** `findTagsByResource(resourceUrn)` is called
- **THEN** all tags associated with that resource are returned

#### Scenario: Delete all associations for a tag
- **WHEN** `deleteByTagId(tagId)` is called
- **THEN** all TaggedItem entries referencing that tag are removed

### Requirement: Tag DTOs
The system SHALL provide `TagDTO`, `CreateTagRequest`, and `UpdateTagRequest` data classes for API serialization, and a `TagDTOMapper` to convert between domain models and DTOs.

#### Scenario: Map domain to response DTO
- **WHEN** `TagDTOMapper.toDTO(tag)` is called
- **THEN** a TagDTO is returned with id, name, slug, and organizationId fields
