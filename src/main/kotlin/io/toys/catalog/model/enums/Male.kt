package io.toys.catalog.model.enums

import org.jooq.EnumType

enum class Male: EnumType {
    MAN, WOMAN, UNISEX;
    override fun getLiteral(): String = name
    override fun getName(): String = javaClass.simpleName
}