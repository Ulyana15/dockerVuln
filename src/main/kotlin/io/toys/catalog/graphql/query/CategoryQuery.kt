package io.toys.catalog.graphql.query

import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.servise.CategoryService
import org.springframework.stereotype.Component

@Component
class CategoryQuery(
    private val service: CategoryService
) : Query {

    fun getCategories() = service.get()
}