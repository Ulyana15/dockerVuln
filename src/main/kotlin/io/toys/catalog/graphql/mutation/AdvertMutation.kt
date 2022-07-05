package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.mapper.AdvertMapper
import io.toys.catalog.mapper.ToyMapper
import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import org.springframework.beans.factory.config.BeanDefinition.SCOPE_PROTOTYPE
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Component
@Scope(value = SCOPE_PROTOTYPE)
class AdvertMutation(
    private val toyMapper: ToyMapper,
    private val advertMapper: AdvertMapper
) : Mutation {

    @Suppress("UNUSED")
    @Transactional
    @GraphQLDescription("create new adv in draft")
    fun createAdvDraft(advert: Advert, category: String): Advert {
        return advert.apply {
//            category = Category(id = UUID.fromString(category))
            type = AdvertType.DRAFT
            advertMapper.addAdvert(this)
            items?.let {
                it.forEach { t ->
                    t.advert = this
                }
                toyMapper.addToyList(it)
            }
        }
    }

}