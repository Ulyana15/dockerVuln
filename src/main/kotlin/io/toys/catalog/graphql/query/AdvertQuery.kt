package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.model.filters.AdvFilter
import io.toys.catalog.repository.AdvertRepository
import io.toys.catalog.servise.AdvertService
import org.springframework.stereotype.Component

@Component
class AdvertQuery(
    private val service: AdvertService
) : Query {

    @GraphQLDescription("get all adverts")
    fun getAdvList(filter: AdvFilter) = service.getList(filter)

}