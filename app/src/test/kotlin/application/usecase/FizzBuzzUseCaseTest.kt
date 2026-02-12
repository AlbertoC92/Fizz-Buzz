package application.usecase

import io.mockk.mockk
import io.mockk.verify
import org.example.app.application.usecase.FizzBuzzUseCase
import org.example.app.domain.FizzBuzzRequest
import org.example.app.domain.repository.StatisticsRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FizzBuzzUseCaseTest {

    private val repository = mockk<StatisticsRepository>(relaxed = true)
    private val useCase = FizzBuzzUseCase(repository)

    @Test
    fun `should return correct fizzbuzz sequence`() {
        // GIVEN
        val request = FizzBuzzRequest(3, 5, 15, "fizz", "buzz")

        // WHEN
        val result = useCase.execute(request)

        // THEN
        assertEquals("1", result[0])
        assertEquals("fizz", result[2])
        assertEquals("buzz", result[4])
        assertEquals("fizzbuzz", result[14])
        assertEquals(15, result.size)
    }

    @Test
    fun `should call repository to save statistics`() {
        // GIVEN
        val request = FizzBuzzRequest(2, 4, 5, "A", "B")

        // WHEN
        useCase.execute(request)

        // THEN
        verify(exactly = 1) { repository.save(request) }
    }
}