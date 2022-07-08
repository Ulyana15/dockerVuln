package io.toys.catalog.repository

import io.toys.catalog.model.pojo.Advert
import io.toys.generated.tables.Adverts
import io.toys.generated.tables.Categories
import io.toys.generated.tables.references.ADVERTS
import io.toys.generated.tables.references.CATEGORIES
import org.jooq.DSLContext
import org.springframework.stereotype.Repository
import java.sql.ResultSet

@Repository
open class AdvertRepository(
    private val jooq: DSLContext
) {
    open fun getList(): MutableList<Advert> = jooq.select()
        .from(ADVERTS)
        .join(CATEGORIES)
        .on(Adverts.ADVERTS.CATEGORY_ID.eq(Categories.CATEGORIES.ID))
        .where(Adverts.ADVERTS.DELETED.isNull)
        .fetch()
        .intoResultSet().toAdvertList()

    open fun insert(advert: Advert): MutableList<Advert> = jooq.insertInto(ADVERTS)
        .columns(Adverts.ADVERTS.TYPE, Adverts.ADVERTS.TITLE, Adverts.ADVERTS.DESCRIPTION, Adverts.ADVERTS.CATEGORY_ID)
        .values(advert.type?.name, advert.title, advert.description, advert.category?.id)
        .returning()
        .fetchInto(Advert::class.java)


    fun ResultSet.toAdvertList() = mutableListOf(
        Advert(
            title = this.getNString("title")
        )
    )
}
