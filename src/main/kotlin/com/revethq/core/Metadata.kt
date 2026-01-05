package com.revethq.core

data class Metadata(
    val identifiers: List<Identifier>? = null,
    val schemaValidations: List<SchemaValidation>? = null,
    val properties: Map<String, Any>? = null
)
