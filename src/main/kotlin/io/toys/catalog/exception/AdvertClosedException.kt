package io.toys.catalog.exception

import java.util.UUID

class AdvertClosedException(id: UUID): IllegalStateException("advert $id is closed")