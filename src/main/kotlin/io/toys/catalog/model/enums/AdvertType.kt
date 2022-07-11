package io.toys.catalog.model.enums

import org.jooq.EnumType

enum class AdvertType: EnumType {
    DRAFT, PUBLISH, EXPIRE, CLOSE;
    override fun getLiteral(): String = name
    override fun getName(): String = javaClass.simpleName
}