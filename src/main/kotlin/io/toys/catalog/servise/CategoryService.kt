package io.toys.catalog.servise

import io.toys.catalog.model.pojo.Category
import org.springframework.stereotype.Service

@Service
class CategoryService(
//    private val repository: CategoryRepository
) {

    fun addCategory(category: Category): Category = Category(
        title = "New toys"
    )
}