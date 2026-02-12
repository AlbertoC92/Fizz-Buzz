package org.example.app.application.usecase

import org.example.app.domain.FizzBuzzRequest
import org.example.app.domain.repository.StatisticsRepository
import org.springframework.stereotype.Service

@Service
class FizzBuzzUseCase(private val repository: StatisticsRepository) {

    fun execute(request: FizzBuzzRequest): List<String> {
        repository.save(request)
        return (1..request.limit).map { i ->
            when {
                i % (request.int1 * request.int2) == 0 -> "${request.str1}${request.str2}"
                i % request.int1 == 0 -> request.str1
                i % request.int2 == 0 -> request.str2
                else -> i.toString()
            }
        }
    }

    fun getStats() = repository.findMostFrequent()
}