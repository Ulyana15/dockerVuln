package io.toys.catalog.servise

import io.toys.catalog.mapper.ToyMapper
import io.toys.catalog.model.pojo.Toy
import mu.KotlinLogging
import org.springframework.stereotype.Service
import java.util.*

@Service
class ToyService(
    private val repository: ToyMapper
) {

    fun getList() = repository.getList()

    fun createBatch(body: List<Toy>) =
        repository.addBatch(body).also { logger.info { "create ${body.size} new toys" } }

    fun deleteBatch(ids: List<UUID>) =
        repository.deleteBatch(ids).also { logger.info { "toys [${ids.joinToString(",")}] was deleted" } }

    companion object {
        private val logger = KotlinLogging.logger { }
    }
}