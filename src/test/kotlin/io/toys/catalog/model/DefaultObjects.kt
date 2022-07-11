package io.toys.catalog.model

import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import io.toys.catalog.model.pojo.Toy

object DefaultObjects {
    val toys = mutableListOf(
        Toy(
            name = "Pickup car",
            manufacture = "TECH-PARK",
            male = Male.MAN,
            condition = ConditionType.NEW,
        ),
        Toy(
            name = "House",
            manufacture = "Shahnai",
            male = Male.UNISEX,
            condition = ConditionType.OLD,
        ),
        Toy(
            name = "Barbie",
            manufacture = "Barbie",
            male = Male.WOMAN,
            condition = ConditionType.OLD,
        )
    )
}