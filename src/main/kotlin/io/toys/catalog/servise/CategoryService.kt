package io.toys.catalog.servise

import io.toys.catalog.model.pojo.Category
import io.toys.catalog.repository.CategoryRepository
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val repository: CategoryRepository
) {

    fun addCategory(category: Category): Category = repository.save(category)
}