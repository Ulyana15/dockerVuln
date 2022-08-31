package io.toys.catalog.core

import io.toys.catalog.BaseContainersTest
import io.toys.catalog.model.DefaultObjects
import io.toys.catalog.model.filters.CategoryFilter
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.servise.CategoryService
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.test.web.servlet.MockMvc

//@AutoConfigureMockMvc
class CategoryTest: BaseContainersTest() {

//    @Autowired
//    private val mvc: MockMvc? = null



    @Test
    @Order(2)
    fun createAndDeleteCategory() {
        val tree = categoryService.getCategoryTree()

        categoryService.create(Category(
            title = "test-category",
            parentId = tree.id
        ))
        val testCategory = categoryService.getList(CategoryFilter(titleLike = "test", forParent = tree.id)).first()

        categoryService.delete(testCategory.id!!)
        val treeNew = categoryService.getCategoryTree()

        assert(tree == treeNew) {
            "trees are different"
        }
    }


    @Test
    fun categoryTreeTest() {
        val tree = categoryService.getCategoryTree()
        assert(tree.subCategories.isNotEmpty()) {
            "main category doesn`t have subcategories"
        }
        tree.subCategories.forEach {
            assert(it.subCategories.isNotEmpty()) {
                "sub category doesn`t have subcategories"
            }

            it.subCategories.forEach {s ->
                assert(s.subCategories.isEmpty()) {
                    "sub category have subcategories"
                }
            }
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