package io.toys.catalog

import io.toys.catalog.model.DefaultObjects
import org.junit.jupiter.api.Test

class ToysTest : BaseContainersTest() {

    @Test
    fun test() {
        val toy = DefaultObjects.toys.random()
        println(toy)
    }

    @Test
    fun test2() {
        val toy = DefaultObjects.toys.random()
        println(toy)
    }

}