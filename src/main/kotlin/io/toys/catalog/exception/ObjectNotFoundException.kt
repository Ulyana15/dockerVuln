package io.toys.catalog.exception

import java.util.*

class ObjectNotFoundException(id: UUID?, type: String?): Exception("${type ?: "object"} ${id?.let { "with id $it" }}  not found")