package io.toys.catalog.servise

import io.toys.catalog.exception.ObjectNotFoundException
import io.toys.catalog.mapper.AdvertMapper
import io.toys.catalog.mapper.CategoryMapper
import io.toys.catalog.model.dto.CategoryTree
import io.toys.catalog.model.filters.CategoryFilter
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import mu.KotlinLogging
import org.springframework.stereotype.Service
import java.util.*

@Service
class CategoryService(
    private val repository: CategoryMapper,
    private val advertRepository: AdvertMapper
) {

    fun getList(filter: CategoryFilter) = repository.getList(filter)

    fun getById(id: UUID): Category? = repository.getById(id)

    fun create(category: Category) =
        repository.create(category).also { logger.info { "new category created ${category.title}" } }

    fun delete(id: UUID) = repository.delete(id).also { logger.info { "category with id $id deleted" } }

    fun getCategoryTree(): CategoryTree {
        val allAdverts = advertRepository.getList()
        val allCategories = repository.getList(CategoryFilter())
        val mainCategory = allCategories.find { it.parentId == null } ?: throw ObjectNotFoundException(
            type = "main category",
            id = null
        )
        return mainCategory.toTree(allCategories, allAdverts)

    }

    private fun Category.toTree(categories: List<Category>, allAdverts: List<Advert>): CategoryTree = CategoryTree(
        id = id,
        title = title,
        adverts = allAdverts.filter { it.categoryId == id },
        description = description,
        subCategories = categories.filter { it.parentId == id }.map { it.toTree(categories, allAdverts) }
    )


    companion object {
        private val logger = KotlinLogging.logger { }
    }
}
