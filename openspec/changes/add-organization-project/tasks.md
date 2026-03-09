## 1. Multi-Module Project Structure
- [x] 1.1 Create `gradle/libs.versions.toml` with Kotlin 2.3.10, Quarkus 3.31.1, ktlint 14.0.1
- [x] 1.2 Update `settings.gradle.kts` to include three submodules
- [x] 1.3 Convert root `build.gradle.kts` to a multi-module root (common config for subprojects)
- [x] 1.4 Update `gradle-wrapper.properties` to Gradle 9.3.1

## 2. Core Module (core)
- [x] 2.1 Create `core/build.gradle.kts` (java-library, no Quarkus)
- [x] 2.2 Move existing source files (Identifier, Metadata, SchemaValidation) into core submodule
- [x] 2.3 Create `Organization.kt` in `com.revethq.core` package
- [x] 2.4 Create `Project.kt` in `com.revethq.core` package

## 3. Persistence Module (persistence-runtime)
- [x] 3.1 Create `persistence-runtime/build.gradle.kts` (Quarkus, Panache, allOpen, noArg)
- [x] 3.2 Create `OrganizationEntity.kt` Panache entity
- [x] 3.3 Create `OrganizationMapper.kt` (entity ↔ domain)
- [x] 3.4 Create `OrganizationRepository.kt` (interface + implementation)
- [x] 3.5 Create `ProjectEntity.kt` Panache entity
- [x] 3.6 Create `ProjectMapper.kt` (entity ↔ domain)
- [x] 3.7 Create `ProjectRepository.kt` (interface + implementation)

## 4. Web Module (web)
- [x] 4.1 Create `web/build.gradle.kts` (Quarkus, REST, Jackson, allOpen)
- [x] 4.2 Create `OrganizationDTO.kt` (response DTO + request DTOs)
- [x] 4.3 Create `OrganizationDTOMapper.kt` (domain ↔ DTO)
- [x] 4.4 Create `ProjectDTO.kt` (response DTO + request DTOs)
- [x] 4.5 Create `ProjectDTOMapper.kt` (domain ↔ DTO)

## 5. Verification
- [x] 5.1 Run `./gradlew build` to confirm compilation across all modules
- [x] 5.2 Run `./gradlew ktlintCheck` to confirm formatting (via ktlintFormat)
