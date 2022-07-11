package io.toys.catalog.repository

import io.toys.catalog.model.pojo.Advert
import io.toys.generated.tables.Adverts
import io.toys.generated.tables.AdvertsToCategories
import io.toys.generated.tables.references.ADVERTS
import io.toys.generated.tables.references.ADVERTS_TO_CATEGORIES
import org.jooq.DSLContext
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Repository
open class AdvertRepository(
    private val jooq: DSLContext
) {

    private val insertFields = listOf(
        Adverts.ADVERTS.TYPE,
        Adverts.ADVERTS.TITLE,
        Adverts.ADVERTS.DESCRIPTION,
    )

    open fun getList(): MutableList<Advert> = jooq.select()
        .from(ADVERTS)
        .where(Adverts.ADVERTS.DELETED.isNull)
        .fetchInto(Advert::class.java)

    @Transactional
    open fun insert(advert: Advert, categoryId: UUID): MutableList<Advert> {
        val newAdverts = jooq.insertInto(ADVERTS)
            .columns(insertFields)
            .values(advert.type, advert.title, advert.description)
            .returning()
            .fetchInto(Advert::class.java)

        jooq.batch(
            jooq.insertInto(
                ADVERTS_TO_CATEGORIES,
                listOf(
                    AdvertsToCategories.ADVERTS_TO_CATEGORIES.ADVERT_ID,
                    AdvertsToCategories.ADVERTS_TO_CATEGORIES.CATEGORY_ID
                )
            ).values(null, null)
        ).apply {
            newAdverts.forEach {
                bind(it.id, categoryId)
            }
        }.execute()
        return newAdverts
    }

}
