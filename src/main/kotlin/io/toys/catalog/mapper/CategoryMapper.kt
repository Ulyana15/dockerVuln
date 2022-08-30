package io.toys.catalog.mapper

import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.pojo.Category
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.util.*

@Mapper
interface CategoryMapper {

    @Insert("INSERT INTO ${Tables.CATEGORIES} (title, description) VALUES (#{title}, #{description});")
    fun add(category: Category)

    fun getById(@Param("id") id: UUID): Category?

    fun getList(): List<Category>

    fun delete(@Param("id") id: UUID)

}
