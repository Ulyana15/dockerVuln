package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import java.time.LocalDateTime
import java.util.UUID

data class Category(
    var id: UUID? = null,
    var created: LocalDateTime? = LocalDateTime.now(),
    @GraphQLIgnore
    var deleted: LocalDateTime? = null,
    var title: String? = null,
    var adverts: List<UUID>? = mutableListOf(),
    var description: String? = null
)
