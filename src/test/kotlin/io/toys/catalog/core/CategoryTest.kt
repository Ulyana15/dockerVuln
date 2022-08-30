package io.toys.catalog.core

import io.toys.catalog.BaseContainersTest
import io.toys.catalog.model.DefaultObjects
import io.toys.catalog.servise.CategoryService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.test.web.servlet.MockMvc

@AutoConfigureMockMvc
class CategoryTest(
    @Autowired private val categoryService: CategoryService
) : BaseContainersTest() {

    @Autowired
    private val mvc: MockMvc? = null

    @Test
    fun successCase() {
        val categoryInput = DefaultObjects.categories.random()

        categoryService.create(categoryInput)
        val categories = categoryService.getList()
        assert(categories.isNotEmpty()) {
            "new category not found"
        }

        val newCategory = categories.find { it.title == categoryInput.title } ?: error("Category not found")
        assert(newCategory.id != null) {
            "id is null"
        }
        assert(newCategory.title == categoryInput.title) {
            "title is different"
        }
        assert(newCategory.description == categoryInput.description) {
            "description is different"
        }

        categoryService.delete(newCategory.id ?: error("id must not be null"))
        val deleted = categoryService.getById(newCategory.id!!) ?: error("deleted category not found")
        assert(deleted.deleted != null) {
            "new category is not deleted"
        }
    }

    /*@Test
    fun test() {
        val result: MvcResult = mvc!!.perform(
            post("/graphql")
                .contentType(MediaType.APPLICATION_JSON)
                .content("")
        )
            .andExpect(status().isOk)
            .andReturn()
    }*/
}