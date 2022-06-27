package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.base.Tables
import io.toys.catalog.model.enums.AdvertType
import javax.persistence.Entity
import javax.persistence.EnumType
import javax.persistence.Enumerated
import javax.persistence.FetchType
import javax.persistence.JoinColumn
import javax.persistence.ManyToOne
import javax.persistence.OneToMany
import javax.persistence.Table

@Entity
@Table(name = Tables.ADVERTS)
data class Advert(
    var title: String? = null,
    @OneToMany(mappedBy = "advert", fetch = FetchType.EAGER)
    var items: List<Toy>? = mutableListOf(),
    var description: String? = null,
    @Enumerated(EnumType.STRING)
    var type: AdvertType? = AdvertType.DRAFT,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    var category: Category? = null
    ) : DBEntity()