package io.toys.catalog.testcontainers

import org.springframework.test.context.DynamicPropertyRegistry
import org.testcontainers.containers.GenericContainer
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.containers.wait.strategy.Wait
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.utility.DockerImageName


@Testcontainers
class TestContainersCluster {

    @Container
    private val database = PostgreSQLContainer(DockerImageName.parse("postgres:13.1-alpine"))
        .withDatabaseName("core")
        .withUsername("root")
        .withPassword("root")
        .withExposedPorts(5432)
//        .withLogConsumer {
//            Slf4jLogConsumer(LoggerFactory.getLogger("{DATABASE}"))
//        }
        .waitingFor(Wait.forListeningPort()).apply {
            start()
        }

    @Container
    private val redis = GenericContainer(DockerImageName.parse("redis:alpine"))
        .withExposedPorts(6379).apply {
            start()
        }


    fun configure(registry: DynamicPropertyRegistry) {
        registry.apply {
            add("spring.datasource.url") {
                "jdbc:postgresql://localhost:${database.firstMappedPort}/core"
            }
            add("spring.redis.port") {
                redis.firstMappedPort
            }
        }
    }
}