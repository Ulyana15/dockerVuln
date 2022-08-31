package io.toys.catalog.model.filters

import java.util.UUID

data class CategoryFilter(
    val ids: List<UUID> = listOf(),
    val titleLike: String? = null,
    val withDeleted: Boolean = false,
    val forParent: UUID? = null
)