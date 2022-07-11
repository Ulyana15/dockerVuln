package io.toys.catalog.servise

import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.filters.ToysFilter
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.repository.AdvertRepository
import io.toys.catalog.repository.ToyRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AdvertService(
    private val advRepository: AdvertRepository,
    private val toyRepository: ToyRepository

) {

    fun getList(): MutableList<Advert> {
        val adverts = advRepository.getList()
        val filter = ToysFilter(
            advertIds = adverts.mapNotNull { it.id }.toMutableList()
        )

        val items = toyRepository.selectList(filter).groupBy { it.advertId }

        return adverts.onEach { it.items = items[it.id] }
    }

    fun insert(advert: Advert, categoryId: UUID): MutableList<Advert> = advRepository.insert(
        advert.apply {
            type = AdvertType.DRAFT
        }, categoryId
    )
}