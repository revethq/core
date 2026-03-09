# Change: Add Tag Domain and URN to Core

## Why
Tags are currently implemented as a documents-specific domain (`com.revethq.documents.domain.Tag`). Since tags are a cross-cutting concept used across multiple Revet applications, the Tag domain model, persistence layer, and web DTOs/mappers should live in `revet-core` as a shared library. The `Urn` data class is also duplicated across `iam/permission` and `notifications` — consolidating it in core gives all services a single shared implementation and provides the foundation for `TaggedItem.resourceUrn`.

## What Changes
- Add `Urn` data class to the `core` module (parsing, wildcard matching, toString)
- Add `Tag` domain model to the `core` module (id, name, slug, organizationId)
- Add generic `TaggedItem` domain model to the `core` module (tagId, resourceUrn) for associating tags with any entity via URN
- Add persistence layer for both `Tag` and `TaggedItem` to `persistence-runtime`
- Add `TagDTO`, `CreateTagRequest`, `UpdateTagRequest`, and `TagDTOMapper` to `web`
- Tags are organization-scoped (each tag belongs to an organization)

## Impact
- Affected specs: none (new capability)
- Affected code: `core/`, `persistence-runtime/`, `web/` modules
- Downstream: `iam/permission`, `notifications`, and `documents` can depend on `revet-core` for `Urn` instead of their own copies; `documents` can use `Tag` and `TaggedItem` from core
