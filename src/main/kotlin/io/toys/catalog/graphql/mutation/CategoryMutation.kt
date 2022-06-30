package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.servise.CategoryService
import org.springframework.stereotype.Component

@Component
class CategoryMutation(
    private val service: CategoryService
): Mutation {

    fun addCategory(category: Category) = service.addCategory(category)
}
