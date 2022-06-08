package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.repository.AdvertRepository
import org.springframework.stereotype.Component

@Component
class AdvertQuery(
    private val repository: AdvertRepository
) : Query {

    @GraphQLDescription("get all adverts")
    fun getAdvList() = repository.findAll()

}