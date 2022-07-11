package io.toys.catalog.model.enums

import org.jooq.EnumType

enum class ConditionType: EnumType {
    NEW, OLD, CRASHED;
    override fun getLiteral(): String = name
    override fun getName(): String = javaClass.simpleName
}