package io.toys.catalog.model.base

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import java.time.LocalDateTime
import java.util.UUID

abstract class DBEntity {
    var id: UUID? = null
    var created: LocalDateTime? = LocalDateTime.now()
    @GraphQLIgnore
    var deleted: LocalDateTime? = null
}