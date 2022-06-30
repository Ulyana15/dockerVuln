package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import java.time.LocalDateTime
import java.util.UUID

data class Category(
    var id: UUID? = null,
    var created: LocalDateTime? = LocalDateTime.now(),
    var title: String? = null,
    @GraphQLIgnore
    var adverts: List<Advert>? = listOf(),
    var description: String? = null
)
