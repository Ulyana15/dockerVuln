package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.model.filters.ToysFilter
import io.toys.catalog.model.pojo.Toy
import io.toys.catalog.servise.ToyService
import org.springframework.stereotype.Component

@Component
class ToysQuery(
    private val toyService: ToyService
) : Query {

    @GraphQLDescription("get all toys")
    fun getList(filter: ToysFilter): List<Toy> = toyService.select(filter)
}