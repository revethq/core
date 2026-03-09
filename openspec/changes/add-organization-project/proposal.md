# Change: Add Organization and Project with multi-module structure

## Why
Organization and Project are core domain concepts used across all Revet applications. They currently live in `revet-documents` but have no framework dependencies at the domain layer, making them natural candidates for `revet-core`. Moving the full stack (domain, persistence, web) here lets any Revet application reuse these models. This also requires restructuring from a single-module project to the standard Revet multi-module layout per the quarkus skill.

## What Changes
- **BREAKING**: Restructure from single-module to multi-module project (core, web, persistence-runtime)
- Add `core` module with existing models (Identifier, Metadata, SchemaValidation) plus Organization and Project domain models
- Add `persistence-runtime` module with Panache entities, repository interfaces/implementations, and entity-domain mappers
- Add `web` module with DTOs, DTO mappers, and REST resources
- Update build toolchain: Kotlin 2.3.10, JVM 25, Gradle 9.3.1, version catalog, ktlint
- Package: `com.revethq.core` (re-packaged from `com.revethq.documents`)
- Resources and services are generic CRUD (no IAM/permission annotations - those stay in consuming applications)

## Impact
- Affected specs: organization (new), project (new)
- Affected code: Full project restructure - root build, settings, new submodule builds, ~15 new source files
- Downstream: `revet-documents` can depend on `revet-core` modules instead of defining its own Organization/Project layers
