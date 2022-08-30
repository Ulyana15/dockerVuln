package io.toys.catalog.api

import io.toys.catalog.model.dto.CategoryInputDto
import io.toys.catalog.servise.CategoryService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

@RestController
@RequestMapping(path = ["/api/v1/category"])
class CategoryApi(
    private val categoryService: CategoryService
) {

    @GetMapping
    fun getList() = categoryService.getList()

    @PostMapping
    fun create(@RequestBody body: CategoryInputDto) = categoryService.create(body)

    @DeleteMapping("/{uuid}")
    fun delete(@PathVariable uuid: UUID) = categoryService.delete(uuid)
}