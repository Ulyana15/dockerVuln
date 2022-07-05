package io.toys.catalog.servise

import io.toys.catalog.model.pojo.Advert
import org.springframework.stereotype.Service

@Service
class AdvertService(
//    private val repository: AdvertRepository
) {

    fun getList(): MutableList<Advert> = mutableListOf(
        Advert(
            "Sale new car"
        )
    )

}