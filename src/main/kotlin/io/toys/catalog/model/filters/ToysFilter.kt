package io.toys.catalog.model.filters

import java.util.UUID

data class ToysFilter(
    val ids: MutableList<UUID>? = null,
    val advertIds: MutableList<UUID>? = null,
    val withDeleted: Boolean = false
)