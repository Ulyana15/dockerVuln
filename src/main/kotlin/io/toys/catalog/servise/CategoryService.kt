package io.toys.catalog.servise

import io.toys.catalog.dao.CategoryMapper
import io.toys.catalog.model.pojo.Category
import org.springframework.stereotype.Service

@Service
class CategoryService(
    private val mapper: CategoryMapper
) {

    fun addCategory(category: Category) = mapper.add(category)
}
