package io.toys.catalog.model.pojo

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore
import io.toys.catalog.model.base.DBEntity
import io.toys.catalog.model.base.Tables
import org.hibernate.annotations.GenericGenerator
import java.time.LocalDateTime
import java.util.UUID
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.GeneratedValue
import javax.persistence.Id
import javax.persistence.OneToMany
import javax.persistence.Table

@Entity
@Table(name = Tables.CATEGORIES)
data class Category(
    @Id
    @GeneratedValue(generator = "uuid4")
    @GenericGenerator(name = "UUID", strategy = "uuid4")
    @Column(columnDefinition = "BINARY(16)")
    var id: UUID?,
    var created: LocalDateTime? = LocalDateTime.now(),
    var title: String? = null,
    @GraphQLIgnore
    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
    var adverts: List<Advert>? = listOf(),
    var description: String? = null
)
