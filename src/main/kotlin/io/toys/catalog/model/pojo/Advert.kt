package io.toys.catalog.model.pojo

import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.enums.AdvertType
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.OneToMany
import javax.persistence.Table

@Entity
@Table(name = Tables.ADVERTS)
data class Advert(
    val title: String,
    @OneToMany(mappedBy = "advert", fetch = FetchType.EAGER)
    val items: List<Toy> = listOf(),
    val description: String?,
    val type: AdvertType = AdvertType.DRAFT
    ) : DBEntity()