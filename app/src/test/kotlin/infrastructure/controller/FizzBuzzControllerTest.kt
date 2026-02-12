package infrastructure.controller

import org.example.app.FizzbuzzApplication
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@SpringBootTest(classes = [FizzbuzzApplication::class])
@AutoConfigureMockMvc
class FizzBuzzControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `endpoint should return 200 and valid json list`() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/api/v1/fizz-buzz")
            .param("int1", "3")
            .param("int2", "5")
            .param("limit", "5")
            .param("str1", "fizz")
            .param("str2", "buzz"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$[2]").value("fizz"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[4]").value("buzz"))
    }
}