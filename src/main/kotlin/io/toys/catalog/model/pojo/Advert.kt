package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.enums.AdvertType
import java.time.LocalDateTime
import java.util.UUID

data class Advert(
    var id: UUID? = null,
    var created: LocalDateTime? = LocalDateTime.now(),
    @GraphQLIgnore
    var deleted: LocalDateTime? = null,
    var title: String,
    var items: List<Toy>? = mutableListOf(),
    var description: String? = null,
    var type: AdvertType? = AdvertType.DRAFT
)