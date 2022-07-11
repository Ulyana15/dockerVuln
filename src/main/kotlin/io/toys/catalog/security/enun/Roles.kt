package io.toys.catalog.security.enun

enum class Roles {
    USER,
    ADMIN;

    override fun toString(): String {
        return this.name.uppercase()
    }
}
