package io.toys.catalog.configuration

import com.expediagroup.graphql.generator.hooks.SchemaGeneratorHooks
import graphql.language.StringValue
import graphql.schema.Coercing
import graphql.schema.GraphQLScalarType
import graphql.schema.GraphQLType
import org.springframework.context.annotation.Configuration
import java.time.LocalDateTime
import java.util.UUID
import kotlin.reflect.KClass
import kotlin.reflect.KType

@Configuration
open class SchemaCustomHook : SchemaGeneratorHooks {

    private val graphqlUUIDType = GraphQLScalarType.newScalar()
        .name("UUID")
        .description("A type representing a formatted java.util.UUID")
        .coercing(object : Coercing<UUID, String> {
            override fun serialize(dataFetcherResult: Any): String = dataFetcherResult.toString()
            override fun parseValue(input: Any): UUID {
                val str = when(input) {
                    is String -> input
                    is StringValue -> input.value
                    else -> error("is not string value")
                }
                return UUID.fromString(str)
            }
            override fun parseLiteral(input: Any): UUID = UUID.fromString(serialize(input))
        })
        .build()

    private val localDateTimeType = GraphQLScalarType.newScalar()
        .name("LocalDateTime")
        .description("A type representing a formatted java.util.UUID")
        .coercing(object : Coercing<LocalDateTime, String> {
            override fun serialize(dataFetcherResult: Any): String = dataFetcherResult.toString()

            override fun parseValue(input: Any): LocalDateTime {
                val str = (input as? StringValue)?.value
                return LocalDateTime.parse(str)
            }

            override fun parseLiteral(input: Any): LocalDateTime = LocalDateTime.parse(serialize(input))
        })
        .build()

//    private val setType = GraphQLScalarType.newScalar()
//        .name("MutableSet")
//        .coercing(object : Coercing<MutableSet<*>, String> {
//            override fun serialize(dataFetcherResult: Any): String = dataFetcherResult.toString()
//
//            override fun parseValue(input: Any): MutableSet<*> {
//                return input as MutableSet<*>
//            }
//
//            override fun parseLiteral(input: Any) = input as MutableSet<*>
//        })
//        .build()




    override fun willGenerateGraphQLType(type: KType): GraphQLType? = when (type.classifier as? KClass<*>) {
        UUID::class -> graphqlUUIDType
        LocalDateTime::class -> localDateTimeType
//        MutableSet::class -> setType
        else -> null
    }
}

