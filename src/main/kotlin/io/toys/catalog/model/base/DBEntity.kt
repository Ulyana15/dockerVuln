package io.toys.catalog.model.base

import java.time.LocalDateTime
import java.util.UUID

abstract class DBEntity {
    var id: UUID? = null
    var created: LocalDateTime? = LocalDateTime.now()
    var deleted: LocalDateTime? = null
}