package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male

data class Toy(
    val name: String,
    val manufacture: String? = null,
    val male: Male,
    val condition: ConditionType,
    @GraphQLIgnore
    var advert: Advert? = null
) : DBEntity()