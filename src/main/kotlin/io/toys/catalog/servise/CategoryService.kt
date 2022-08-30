package io.toys.catalog.servise

import io.toys.catalog.mapper.CategoryMapper
import io.toys.catalog.model.dto.CategoryInputDto
import io.toys.catalog.model.pojo.Category
import mu.KotlinLogging
import org.springframework.stereotype.Service
import java.util.*

@Service
class CategoryService(
    private val repository: CategoryMapper
) {

    fun getList() = repository.getList()

    fun getById(id: UUID): Category? = repository.getById(id)

    fun create(category: CategoryInputDto) =
        repository.add(category.toCategory()).also { logger.info { "new category created ${category.title}" } }

    fun delete(id: UUID) = repository.delete(id).also { logger.info { "category with id $id deleted" } }


    private fun CategoryInputDto.toCategory() = Category(
        title = this.title,
        description = this.description
    )

    companion object {
        private val logger = KotlinLogging.logger { }
    }
}
