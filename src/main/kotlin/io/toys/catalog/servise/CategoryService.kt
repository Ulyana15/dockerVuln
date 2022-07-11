package io.toys.catalog.servise

import io.toys.catalog.model.pojo.Category
import io.toys.catalog.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val categoryRepository: CategoryRepository
) {

    //    fun addCategory(category: io.toys.generated.tables.pojos.Categories): MutableList<io.toys.generated.tables.pojos.Categories> = categoryRepository.insert(category)
    fun get(): List<Category> = categoryRepository.selectList()

    fun add(category: Category): MutableList<Category> = categoryRepository.insert(category)

}