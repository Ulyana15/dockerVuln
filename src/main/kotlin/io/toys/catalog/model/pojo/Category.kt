package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import java.time.LocalDateTime
import java.util.UUID

data class Category(
    var title: String? = null,
    @GraphQLIgnore
    var adverts: List<Advert>? = listOf(),
    var description: String? = null
): DBEntity()
