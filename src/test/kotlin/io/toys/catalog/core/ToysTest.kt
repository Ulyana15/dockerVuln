package io.toys.catalog.core

import io.toys.catalog.BaseContainersTest
import io.toys.catalog.model.DefaultObjects
import io.toys.catalog.servise.AdvertService
import io.toys.catalog.servise.CategoryService
import io.toys.catalog.servise.ToyService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired

class ToysTest(
    @Autowired private val toyService: ToyService,
    @Autowired private val advertService: AdvertService,
    @Autowired private val categoryService: CategoryService
) : BaseContainersTest() {

    @Test
    fun successCase() {
        // create category
        val categoryInput = DefaultObjects.categories.random()
        categoryService.create(categoryInput)
        val category = categoryService.getList().first()

        // create adv
        val advertInput = DefaultObjects.adverts.first().apply { this.categoryId = category.id }
        advertService.create(advertInput)
        val advert = advertService.getList().first()

        // create toys
        val toy = DefaultObjects.toys.random().apply { this.advertId = advert.id }
        toyService.createBatch(listOf(toy))

        val toys = toyService.getList()
        assert(toys.size == 1) {
            "toy ${toy.name} do not created"
        }

        // delete toys
        toyService.deleteBatch(toys.mapNotNull { it.id })

        val toysAfterDelete = toyService.getList()
        assert(toysAfterDelete.isEmpty()) {
            "toy do not deleted"
        }
    }

}