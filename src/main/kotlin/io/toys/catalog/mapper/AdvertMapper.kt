package io.toys.catalog.mapper

import io.toys.catalog.model.pojo.Advert
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import org.springframework.stereotype.Component
import java.util.*

@Mapper
@Component
interface AdvertMapper {
    fun getList(): List<Advert>

    fun getById(@Param("id") id: UUID): Advert?

    fun addAdvert(advert: Advert)

    fun update(advert: Advert)

    fun delete(@Param("id") id: UUID)
}