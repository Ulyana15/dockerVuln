package io.toys.catalog.model.dto

import java.util.UUID

data class CategoryInputDto(
    var title: String? = null,
    var parentId: UUID? = null,
    var description: String? = null
)