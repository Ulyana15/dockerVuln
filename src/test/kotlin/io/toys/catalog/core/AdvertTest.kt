package io.toys.catalog.core

import io.toys.catalog.BaseContainersTest
import io.toys.catalog.model.DefaultObjects
import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.servise.AdvertService
import io.toys.catalog.servise.CategoryService
import io.toys.catalog.servise.ToyService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired

class AdvertTest(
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

        // publish adv
        advertService.publish(advert.id!!)
        val advertPub = advertService.getById(advert.id!!)

        assert(advertPub != null) {
            "advert not found"
        }
        assert(advertPub?.type == AdvertType.PUBLISH) {
            "advert did not published"
        }

        // delete advert
        advertService.delete(advertPub?.id!!)
        val advertDel = advertService.getById(advertPub.id!!) ?: error("advert not found after delete")

        assert(advertDel.deleted != null) {
            "toy do not deleted"
        }
    }
}