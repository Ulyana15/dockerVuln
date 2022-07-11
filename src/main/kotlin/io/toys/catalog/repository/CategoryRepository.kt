package io.toys.catalog.repository

import io.toys.catalog.model.pojo.Category
import io.toys.generated.tables.AdvertsToCategories
import io.toys.generated.tables.Categories
import io.toys.generated.tables.references.ADVERTS_TO_CATEGORIES
import io.toys.generated.tables.references.CATEGORIES
import org.jooq.DSLContext
import org.jooq.impl.DSL.multiset
import org.jooq.impl.DSL.select
import org.springframework.stereotype.Repository

@Repository
open class CategoryRepository(
    private val jooq: DSLContext,
) {

    open fun selectList(): MutableList<Category> = jooq.select(
        Categories.CATEGORIES.ID,
        Categories.CATEGORIES.CREATED,
        Categories.CATEGORIES.DELETED,
        Categories.CATEGORIES.TITLE,
        Categories.CATEGORIES.DESCRIPTION,
        multiset(
            select(AdvertsToCategories.ADVERTS_TO_CATEGORIES.ADVERT_ID)
                .from(ADVERTS_TO_CATEGORIES)
                .where(AdvertsToCategories.ADVERTS_TO_CATEGORIES.CATEGORY_ID.eq(Categories.CATEGORIES.ID))
        ).`as`(Category::adverts.name)
    )
        .from(CATEGORIES)
        .where(Categories.CATEGORIES.DELETED.isNull)
        .fetchInto(Category::class.java)

    open fun insert(category: Category): MutableList<Category> = jooq.insertInto(CATEGORIES)
        .set(Categories.CATEGORIES.TITLE, category.title)
        .returning()
        .fetchInto(Category::class.java)
}
