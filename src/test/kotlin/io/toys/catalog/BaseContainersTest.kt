package io.toys.catalog

import io.toys.catalog.testcontainers.TestContainersCluster
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource

@SpringBootTest
open class BaseContainersTest {
    companion object {
        private val cluster = TestContainersCluster()

        @JvmStatic
        @DynamicPropertySource
        fun configure(registry: DynamicPropertyRegistry) {
            cluster.configure(registry)
        }
    }
}