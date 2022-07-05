//package io.toys.catalog.model.filters
//
//import io.toys.catalog.model.enums.AdvertType
//import io.toys.catalog.model.pojo.Advert
//import io.toys.catalog.model.pojo.Category
//import org.springframework.data.domain.Example
//import org.springframework.data.domain.ExampleMatcher
//import org.springframework.data.domain.Sort.Direction
//
//data class AdvFilter(
//    val category: Category?,
//    val title: String? = null,
//    val type: AdvertType = AdvertType.PUBLISH,
//    val offset: Int? = 0,
//    val limit: Int? = 50,
//    val direction: Direction? = Direction.ASC,
//    val sortBy: String? = Advert::created.name
//) {
//
//    fun getExample(): Example<Advert> {
//        val matcher = ExampleMatcher.matchingAny()
//        title ?: matcher.withIgnorePaths(Advert::items.name, Advert::description.name)
//
//        if (title != null) {
//            matcher.withMatcher(
//                Advert::items.name,
//                ExampleMatcher.GenericPropertyMatcher().storeDefaultMatching().contains().ignoreCase()
//            )
//        } else {
//            matcher.withIgnorePaths(Advert::items.name)
//        }
//
//        return Example.of(
//            Advert(
//                title = title,
//                type = type,
//                description = null,
//                category = category
//            ), matcher
//        )
//    }
//}