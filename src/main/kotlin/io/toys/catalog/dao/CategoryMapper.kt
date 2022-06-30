package io.toys.catalog.dao

import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.pojo.Category
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Mapper

@Mapper
interface CategoryMapper {

    @Insert("INSERT INTO ${Tables.CATEGORIES} (title, description) VALUES (#{title}, #{description});")
    fun add(category: Category) = 1
}
