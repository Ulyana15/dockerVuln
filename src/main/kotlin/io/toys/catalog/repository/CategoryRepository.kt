package io.toys.catalog.repository

import io.toys.catalog.model.pojo.Category
import io.toys.generated.tables.Categories
import io.toys.generated.tables.references.CATEGORIES
import org.jooq.DSLContext
import org.springframework.stereotype.Repository

@Repository
open class CategoryRepository(
    private val jooq: DSLContext,
) {
    open fun select(): MutableList<Category> = jooq.select()
        .from(CATEGORIES)
        .where(Categories.CATEGORIES.DELETED.isNull)
        .fetch()
        .into(Category::class.java)

    open fun insert(category: Category): MutableList<Category> = jooq.insertInto(CATEGORIES)
        .set(Categories.CATEGORIES.TITLE, category.title)
        .returning()
        .fetch()
        .into(Category::class.java)
}
