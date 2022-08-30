package io.toys.catalog.exception

import java.util.UUID

class AdvertAlreadyPublished(id: UUID) : IllegalStateException("advert with id $id already published")