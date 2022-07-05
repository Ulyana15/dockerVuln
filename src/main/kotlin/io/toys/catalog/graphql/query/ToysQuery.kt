package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import io.toys.catalog.model.pojo.Toy
import org.springframework.stereotype.Component

@Component
class ToysQuery(
//    private val repository: ToyRepository
) : Query {

    @GraphQLDescription("get all toys")
    fun getAllToys(): List<Toy> = listOf(
        Toy(
            name = "Car",
            male = Male.MAN,
            condition = ConditionType.NEW
        )
    )
}