package io.toys.catalog.model.pojo

import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import java.util.*

data class Toy(
    val name: String? = null,
    val manufacture: String? = null,
    val male: Male? = null,
    val condition: ConditionType? = null,
    var advertId: UUID? = null
) : DBEntity()