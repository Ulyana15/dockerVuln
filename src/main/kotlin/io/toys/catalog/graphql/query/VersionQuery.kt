package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import org.springframework.stereotype.Component

@Component
class VersionQuery : Query {

    @GraphQLDescription("get current version")
    fun getVersion() = Version()

    data class Version(
        val version: String = "0.2-jooq"
    )
}

