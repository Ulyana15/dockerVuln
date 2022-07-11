package io.toys.catalog

import io.toys.catalog.configuration.JooqConfiguration
import org.jooq.DSLContext
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Import


@SpringBootApplication
open class CatalogApplication

fun main(args: Array<String>) {
    runApplication<CatalogApplication>(*args)
}
