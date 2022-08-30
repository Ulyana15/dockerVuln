package io.toys.catalog.model.base

import com.fasterxml.jackson.annotation.JsonFilter
import com.fasterxml.jackson.annotation.JsonInclude
import java.time.LocalDateTime
import java.util.UUID

abstract class DBEntity {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    var id: UUID? = null
    @JsonInclude(JsonInclude.Include.NON_NULL)
    var created: LocalDateTime? = LocalDateTime.now()
    @JsonInclude(JsonInclude.Include.NON_NULL)
    var deleted: LocalDateTime? = null
}