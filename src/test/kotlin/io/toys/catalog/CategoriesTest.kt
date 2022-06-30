package io.toys.catalog

import jdk.jfr.ContentType
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.MvcResult
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@AutoConfigureMockMvc
class CategoriesTest : BaseContainersTest() {

    @Autowired
    private val mvc: MockMvc? = null

    @Test
    fun test() {
        val result: MvcResult = mvc!!.perform(
            post("/graphql")
                .contentType(MediaType.APPLICATION_JSON)
                .content("")
        )
            .andExpect(status().isOk)
            .andReturn()
    }
}