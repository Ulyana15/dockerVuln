package io.toys.catalog.model.dto

import io.toys.catalog.model.pojo.Advert

data class CategoryInputDto(
    var title: String? = null,
//    var adverts: List<Advert>? = listOf(),
    var description: String? = null
)