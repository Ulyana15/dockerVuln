package io.toys.catalog.servise

import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.repository.AdvertRepository
import org.springframework.stereotype.Service

@Service
class AdvertService(
    private val repository: AdvertRepository
) {

    fun getList(): MutableList<Advert> = repository.getList()

    fun insert(advert: Advert): MutableList<Advert> = repository.insert(advert)
}