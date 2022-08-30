package io.toys.catalog.model.pojo

import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.enums.AdvertType
import java.util.UUID

data class Advert(
    var title: String? = null,
    var items: List<Toy>? = mutableListOf(),
    var description: String? = null,
    var type: AdvertType? = AdvertType.DRAFT,
    var categoryId: UUID? = null
) : DBEntity()