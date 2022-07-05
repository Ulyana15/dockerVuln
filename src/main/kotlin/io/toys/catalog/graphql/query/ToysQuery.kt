package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.mapper.ToyMapper
import io.toys.catalog.model.pojo.Toy
import org.springframework.stereotype.Component

@Component
class ToysQuery(
    private val mapper: ToyMapper
) : Query {

    @GraphQLDescription("get all toys")
    fun getAllToys(): List<Toy> = mapper.getFilteredList()
}