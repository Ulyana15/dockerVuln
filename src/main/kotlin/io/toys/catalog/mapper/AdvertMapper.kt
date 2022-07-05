package io.toys.catalog.mapper

import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.pojo.Advert
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Mapper
import org.springframework.stereotype.Component
import java.util.UUID

@Mapper
@Component
interface AdvertMapper {
    fun getListByFilter(): List<Advert>


//    @Insert("SELECT UUID() INSERT INTO ${Tables.ADVERTS} (title, description, type) VALUES (#{title}, #{description}, #{type});")
    fun addAdvert(advert: Advert)
}