package io.toys.catalog.mapper

import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.pojo.Toy
import org.apache.ibatis.annotations.Insert
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.util.*

@Mapper
interface ToyMapper {

    fun getList(): List<Toy>

    @Insert("INSERT INTO ${Tables.TOYS} (name, manufacture, male, condition) VALUES (#{name}, #{manufacture}, #{male}, #{condition});")
    fun addToy(toy: Toy)

    fun addBatch(@Param("list") list: List<Toy>)

    fun deleteBatch(@Param("ids") ids: List<UUID>)

}