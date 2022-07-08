package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.servise.AdvertService
import org.springframework.beans.factory.config.BeanDefinition.SCOPE_PROTOTYPE
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Component
@Scope(value = SCOPE_PROTOTYPE)
open class AdvertMutation(
//    private val toyRepository: ToyRepository,
    private val advService: AdvertService
) : Mutation {

    @Suppress("UNUSED")
    @Transactional
    @GraphQLDescription("create new adv in draft")
    open fun createAdvDraft(advert: Advert, categoryUuid: String): MutableList<Advert> {
        return advService.insert(advert.apply {
            type = AdvertType.DRAFT
            category = Category(categoryUuid)
        }).onEach { adv ->
            adv.items?.forEach { i ->
                i.advert = adv
            }
        }
    }

}