package io.toys.catalog.repository

import io.toys.catalog.model.filters.ToysFilter
import io.toys.catalog.model.pojo.Toy
import io.toys.generated.tables.Toys
import io.toys.generated.tables.references.TOYS
import org.jooq.DSLContext
import org.springframework.stereotype.Repository

@Repository
open class ToyRepository(
    private val jooq: DSLContext
) {

    private val insertColumns = listOf(
        Toys.TOYS.NAME,
        Toys.TOYS.MANUFACTURE,
        Toys.TOYS.MALE,
        Toys.TOYS.CONDITION,
        Toys.TOYS.ADVERT_ID
    )

    open fun selectList(filter: ToysFilter): List<Toy> =
        jooq.selectFrom(TOYS).where("true").apply {
            if (!filter.withDeleted) {
                and(Toys.TOYS.DELETED.isNull)
            }
            filter.ids?.let { and(Toys.TOYS.ID.`in`(it)) }
            filter.advertIds?.let { and(Toys.TOYS.ADVERT_ID.`in`(it)) }

        }.fetchInto(Toy::class.java)

    open fun insert(toys: MutableList<Toy>): IntArray? = jooq.batch(
        jooq.insertInto(TOYS, insertColumns).values(null, null, null, null, null)
    ).apply {
        toys.forEach {
            bind(it.name, it.manufacture, it.male, it.condition, it.advertId)
        }
    }.execute()

}