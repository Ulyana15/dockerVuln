package io.toys.catalog.dao

import io.toys.catalog.model.pojo.Advert
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Select
import org.springframework.stereotype.Component

@Mapper
@Component
interface AdvertMapper {
//    @Select("SELECT /*a.id, */a.title, a.creared, a.deleted FROM adverts a")
    fun getListByFilter(): List<Advert>
}