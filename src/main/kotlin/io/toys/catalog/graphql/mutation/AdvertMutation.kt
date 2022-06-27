package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.repository.AdvertRepository
import io.toys.catalog.repository.ToyRepository
import org.springframework.beans.factory.config.BeanDefinition.SCOPE_PROTOTYPE
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Component
@Scope(value = SCOPE_PROTOTYPE)
class AdvertMutation(
    private val toyRepository: ToyRepository,
    private val advRepository: AdvertRepository
) : Mutation {

    @Suppress("UNUSED")
    @Transactional
    @GraphQLDescription("create new adv in draft")
    fun createAdvDraft(advert: Advert, category: String): Advert = with(advert) {
        advert.category = Category(id = UUID.fromString(category))
        type = AdvertType.DRAFT
        advRepository.save(this)
        items?.let {
            it.forEach { t ->
                t.advert = this
            }
            toyRepository.saveAll(it)
        }
        this
    }

}