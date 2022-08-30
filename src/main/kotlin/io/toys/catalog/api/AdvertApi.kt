package io.toys.catalog.api

import io.toys.catalog.model.pojo.Advert
import io.toys.catalog.servise.AdvertService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/v1/advert"])
class AdvertApi(
    private val service: AdvertService
) {

    @GetMapping
    fun getList() = service.getList()

    @PostMapping
    fun create(@RequestBody body: Advert) = service.create(body)
}