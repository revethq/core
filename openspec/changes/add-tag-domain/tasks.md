## 1. Core Domain Models
- [x] 1.1 Add `Urn` data class to `core/src/main/kotlin/com/revethq/core/Urn.kt` (parse, parseOrThrow, matches, toString)
- [x] 1.2 Add `Tag` data class to `core/src/main/kotlin/com/revethq/core/Tag.kt`
- [x] 1.3 Add `TaggedItem` data class to `core/src/main/kotlin/com/revethq/core/TaggedItem.kt`

## 2. Persistence Layer
- [x] 2.1 Add `TagEntity` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/entity/TagEntity.kt`
- [x] 2.2 Add `TaggedItemEntity` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/entity/TaggedItemEntity.kt`
- [x] 2.3 Add `TagMapper` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/mapper/TagMapper.kt`
- [x] 2.4 Add `TaggedItemMapper` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/mapper/TaggedItemMapper.kt`
- [x] 2.5 Add `TagRepository` interface and `TagRepositoryImpl` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/`
- [x] 2.6 Add `TaggedItemRepository` interface and `TaggedItemRepositoryImpl` to `persistence-runtime/src/main/kotlin/com/revethq/core/repository/`

## 3. Web Layer
- [x] 3.1 Add `TagDTO`, `CreateTagRequest`, `UpdateTagRequest` to `web/src/main/kotlin/com/revethq/core/dto/TagDTO.kt`
- [x] 3.2 Add `TagDTOMapper` to `web/src/main/kotlin/com/revethq/core/api/mapper/TagDTOMapper.kt`

## 4. Validation
- [x] 4.1 Verify project compiles with `./gradlew build`
