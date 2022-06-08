package io.toys.catalog.graphql.mutation

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Mutation
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.repository.AdvertRepository
import io.toys.catalog.repository.ToyRepository
import org.springframework.beans.factory.config.BeanDefinition.SCOPE_PROTOTYPE
import org.springframework.context.annotation.Scope
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Component
@Scope(value = SCOPE_PROTOTYPE)
class AdvertMutation(
    private val toyRepository: ToyRepository,
    private val advRepository: AdvertRepository
) : Mutation {

    @Transactional
    @GraphQLDescription("create new adv")
    fun createAdv(advert: Advert) = advert.run {
        advRepository.save(this)
        items.forEach {
            it.advert = this
        }
        toyRepository.saveAll(items)
    }

}