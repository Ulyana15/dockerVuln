package io.toys.catalog.graphql.query

import com.expediagroup.graphql.generator.annotations.GraphQLDescription
import com.expediagroup.graphql.server.operations.Query
import org.springframework.stereotype.Component
import java.io.File

@Component
class VersionQuery : Query {

    @GraphQLDescription("get current version")
    fun getVersion() = Version(version())

    data class Version(
        val version: String
    )

    private fun version() = File(GRADLE_PROPS)
        .readLines()
        .singleOrNull { it.contains(VERSION) }
        ?.substringAfter(VERSION) ?: DEFAULT

    companion object {
        const val GRADLE_PROPS = "gradle.properties"
        const val VERSION = "version="
        const val DEFAULT = "Unknown"
    }
}

