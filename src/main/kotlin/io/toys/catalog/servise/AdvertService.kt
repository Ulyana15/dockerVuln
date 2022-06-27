package io.toys.catalog.servise

import io.toys.catalog.model.filters.AdvFilter
import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.repository.AdvertRepository
import org.springframework.data.domain.Example
import org.springframework.data.domain.ExampleMatcher
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class AdvertService(
    private val repository: AdvertRepository
) {

    fun getList(filter: AdvFilter): MutableList<Advert> = repository.findAll(filter.getExample())

}