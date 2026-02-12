package infrastructure.adapter

import org.example.app.domain.FizzBuzzRequest
import org.example.app.infrastructure.adapter.InMemoryStatisticsRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class InMemoryStatisticsRepositoryTest {

    private lateinit var repository: InMemoryStatisticsRepository

    @BeforeEach
    fun setup() {
        repository = InMemoryStatisticsRepository()
    }

    @Test
    fun `should identify the most frequent request`() {
        // GIVEN
        val requestA = FizzBuzzRequest(3, 5, 10, "fizz", "buzz")
        val requestB = FizzBuzzRequest(2, 4, 10, "apple", "pie")

        // WHEN
        repository.save(requestA)
        repository.save(requestB)
        repository.save(requestB)

        val result = repository.findMostFrequent()

        // THEN
        assertEquals(requestB, result?.first)
        assertEquals(2L, result?.second)
    }
}