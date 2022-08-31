package io.toys.catalog.model.pojo

import com.fasterxml.jackson.annotation.JsonInclude
import io.toys.catalog.model.base.DBEntity
import java.util.UUID

data class Category(
    var title: String? = null,
    var adverts: List<Advert>? = listOf(),
    @JsonInclude(JsonInclude.Include.NON_NULL)
    var description: String? = null,
    var parentId: UUID? = null
) : DBEntity()
