package io.toys.catalog.servise

import io.toys.catalog.model.filters.ToysFilter
import io.toys.catalog.model.pojo.Toy
import io.toys.catalog.repository.ToyRepository
import org.springframework.stereotype.Service

@Service
class ToyService(
    private val toyRepository: ToyRepository
) {

    fun select(filter: ToysFilter) = toyRepository.selectList(filter)

    fun insert(toys: MutableList<Toy>) = toyRepository.insert(toys)
}