package io.toys.catalog.mapper

import io.toys.catalog.model.filters.CategoryFilter
import io.toys.catalog.model.pojo.Category
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.util.*

@Mapper
interface CategoryMapper {

    fun create(category: Category)

    fun getById(@Param("id") id: UUID): Category?

    fun getList(@Param("filter") filter: CategoryFilter): List<Category>

    fun delete(@Param("id") id: UUID)

}
