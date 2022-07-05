//package io.toys.catalog.repository
//
//import io.toys.catalog.model.enums.AdvertType
//import io.toys.catalog.model.pojo.Advert
//import org.springframework.data.jpa.repository.JpaRepository
//import java.util.UUID
//
//interface AdvertRepository: JpaRepository<Advert, UUID> {
//    fun getAdvertByTypeIn(type: List<AdvertType>): List<Advert>
//}