package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import java.util.UUID

data class Category(
    var title: String? = null,
    @GraphQLIgnore
    var adverts: List<Advert>? = listOf(),
    var description: String? = null
) : DBEntity() {

    constructor(uuid: String): this() {
        id = UUID.fromString(uuid)
    }
}
