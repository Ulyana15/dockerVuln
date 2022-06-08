package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.enums.ConditionType
import io.toys.catalog.model.enums.Male
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.JoinColumn
import javax.persistence.ManyToOne
import javax.persistence.Table

@Entity
@Table(name = Tables.TOYS)
data class Toy(
    val name: String,
    val manufacture: String?,
    val male: Male,
    val condition: ConditionType,
    @GraphQLIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "advert_id")
    var advert: Advert? = null
) : DBEntity()