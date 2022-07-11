package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.pojo.Toy
import io.toys.catalog.servise.ToyService
import org.springframework.stereotype.Component

@Component
class ToyMutation(
    private val toyService: ToyService
): Mutation {

    fun insert(toys: MutableList<Toy>) = toyService.insert(toys)
}