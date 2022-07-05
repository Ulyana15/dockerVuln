package io.toys.catalog.servise

import io.toys.catalog.mapper.AdvertMapper
import io.toys.catalog.model.pojo.Advert
import org.springframework.stereotype.Service

@Service
class AdvertService(
    private val advertMapper: AdvertMapper
) {

    fun getList(): List<Advert> = advertMapper.getListByFilter()

}