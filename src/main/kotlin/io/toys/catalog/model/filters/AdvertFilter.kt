package io.toys.catalog.model.filters

import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.enums.SortDirection
import java.util.*

data class AdvertFilter(
    val categoryId: UUID? = null,
    val titleLike: String? = null,
    val type: AdvertType = AdvertType.PUBLISH,
    val offset: Int? = 0,
    val limit: Int? = 50,
    val direction: SortDirection? = SortDirection.ASC,
    val sortBy: String? = null
)