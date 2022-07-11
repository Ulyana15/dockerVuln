package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.servise.AdvertService
import org.springframework.stereotype.Component
import java.util.UUID

@Component
open class AdvertMutation(
    private val advService: AdvertService
) : Mutation {

    @GraphQLDescription("create new adv in draft")
    open fun createAdvDraft(advert: Advert, categoryId: UUID): MutableList<Advert> =
        advService.insert(advert, categoryId)
}