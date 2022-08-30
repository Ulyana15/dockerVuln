package io.toys.catalog.api

import io.toys.catalog.model.pojo.Toy
import io.toys.catalog.servise.ToyService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/v1/toy"])
class ToyApi(
    private val service: ToyService
) {
    
    @GetMapping
    fun getList() = service.getList()

    @PostMapping
    fun create(
        @RequestBody body: List<Toy>
    ) = service.createBatch(body)

}