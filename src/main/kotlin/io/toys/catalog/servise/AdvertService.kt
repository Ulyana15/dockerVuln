package io.toys.catalog.servise

import io.toys.catalog.exception.AdvertAlreadyPublished
import io.toys.catalog.exception.AdvertClosedException
import io.toys.catalog.exception.ObjectNotFoundException
import io.toys.catalog.mapper.AdvertMapper
import io.toys.catalog.model.enums.AdvertType
import io.toys.catalog.model.pojo.Advert
import mu.KotlinLogging
import org.springframework.stereotype.Service
import java.util.*

@Service
class AdvertService(
    private val advertRepository: AdvertMapper
) {

    fun getList(): List<Advert> = advertRepository.getList()

    fun getById(id: UUID): Advert? = advertRepository.getById(id)


    fun create(advert: Advert) = advertRepository.addAdvert(advert)
        .also { logger.info { "create new advert '${advert.title}' for category '${advert.categoryId}'" } }

    fun publish(id: UUID) {
        val advert = advertRepository.getById(id) ?: throw ObjectNotFoundException(id, Advert::class.java.simpleName)

        when (advert.type) {
            AdvertType.PUBLISH -> throw AdvertAlreadyPublished(id)
            AdvertType.CLOSE -> throw AdvertClosedException(id)
            else -> advertRepository.update(
                advert.apply { type = AdvertType.PUBLISH }
            ).also { logger.info { "advert ${advert.id} is published" } }
        }
    }

    fun delete(id: UUID) = advertRepository.delete(id).also { logger.info { "advert $id is deleted" } }

    companion object {
        private val logger = KotlinLogging.logger { }
    }

}