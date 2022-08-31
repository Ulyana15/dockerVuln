package io.toys.catalog.model

import io.toys.catalog.model.dto.CategoryInputDto
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.model.pojo.Toy

object DefaultObjects {

    val categories = mutableListOf(
        Category(
            title = "Toys"
        ),
        Category(
            title = "Cars"
        ),
        Category(
            title = "Houses"
        ),
        Category(
            title = "Other"
        )
    )
    val adverts = mutableListOf(
        Advert(
            title = "Sell one object"
        ),
        Advert(
            title = "Sell two object"
        )
    )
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