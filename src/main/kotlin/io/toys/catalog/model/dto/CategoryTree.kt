package io.toys.catalog.model.dto

import io.toys.catalog.model.pojo.Advert
import java.util.*

data class CategoryTree(
    var id: UUID? = null,
    var title: String? = null,
    var adverts: List<Advert>? = mutableListOf(),
    var description: String? = null,
    var subCategories: List<CategoryTree> = mutableListOf()
)