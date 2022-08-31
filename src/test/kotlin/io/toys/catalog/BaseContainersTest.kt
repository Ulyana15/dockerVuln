package io.toys.catalog

import io.toys.catalog.model.filters.CategoryFilter
import io.toys.catalog.model.pojo.Category
import io.toys.catalog.servise.CategoryService
import io.toys.catalog.testcontainers.TestContainersCluster
import org.junit.jupiter.api.AfterAll
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.TestInstance
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import java.util.*

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BaseContainersTest {

    @Autowired
    protected lateinit var categoryService: CategoryService

    fun createBaseCategories() {
        categoryService.create(Category(title = "toys"))
        val mainCategory = categoryService.getList(CategoryFilter(titleLike = "toys")).first()

        categoryService.create(Category(
            title = "cars",
            description = "Category for all cars",
            parentId = mainCategory.id
        ))
        val cars = categoryService.getList(CategoryFilter(titleLike = "cars")).first()

        categoryService.create(Category(
            title = "dolls",
            description = "Category for all dolls",
            parentId = mainCategory.id
        ))
        val dolls = categoryService.getList(CategoryFilter(titleLike = "dolls")).first()


        categoryService.create(Category(
            title = "other",
            description = "other toys",
            parentId = mainCategory.id
        ))
        val other = categoryService.getList(CategoryFilter(titleLike = "other")).first()

        categoryService.create(Category(
            title = "inertia",
            parentId = cars.id
        ))
        val carsInertia = categoryService.getList(CategoryFilter(titleLike = "inertia")).first()


        categoryService.create(Category(
            title = "music",
            parentId = cars.id
        ))
        val carsMusic = categoryService.getList(CategoryFilter(titleLike = "music")).first()


        categoryService.create(Category(
            title = "robots",
            parentId = dolls.id
        ))
        val dollRobot = categoryService.getList(CategoryFilter(titleLike = "robots")).first()

        categoryService.create(Category(
            title = "music",
            parentId = dolls.id
        ))
        val dollMusic = categoryService.getList(CategoryFilter(titleLike = "music")).first()

        categoryService.create(Category(
            title = "houses",
            parentId = other.id
        ))
        val houses = categoryService.getList(CategoryFilter(titleLike = "houses")).first()

    }

    private fun deleteAllCategories() {
        val categoryIds = categoryService.getList(CategoryFilter()).mapNotNull { it.id }
        categoryIds.forEach {
            categoryService.delete(it)
        }
    }

    @BeforeAll
    fun beforeTests() {
        createBaseCategories()
    }

    @AfterAll
    fun after() {
        deleteAllCategories()
    }


    companion object {
        private val cluster = TestContainersCluster()

        @JvmStatic
        @DynamicPropertySource
        fun configure(registry: DynamicPropertyRegistry) {
            cluster.configure(registry)
        }
    }
}