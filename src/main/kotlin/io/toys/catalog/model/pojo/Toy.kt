package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import java.time.LocalDateTime
import java.util.UUID

data class Toy(
    var id: UUID? = null,
    var created: LocalDateTime? = LocalDateTime.now(),
    @GraphQLIgnore
    var deleted: LocalDateTime? = null,
    val name: String,
    val manufacture: String? = null,
    val male: Male,
    val condition: ConditionType,
    var advertId: UUID? = null
)