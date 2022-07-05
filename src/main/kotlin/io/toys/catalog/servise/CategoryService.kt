package io.toys.catalog.servise

import io.toys.catalog.mapper.CategoryMapper
import io.toys.catalog.model.pojo.Category
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val mapper: CategoryMapper
) {

    fun addCategory(category: Category): Category {
        mapper.add(category)
        return category
    }
}
