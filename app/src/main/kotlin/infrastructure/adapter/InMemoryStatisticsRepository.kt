package org.example.app.infrastructure.adapter

import org.example.app.domain.FizzBuzzRequest
import org.example.app.domain.repository.StatisticsRepository
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryStatisticsRepository : StatisticsRepository {
    private val stats = ConcurrentHashMap<FizzBuzzRequest, Long>()

    override fun save(request: FizzBuzzRequest) {
        stats.compute(request) { _, count -> (count ?: 0L) + 1L }
    }

    override fun findMostFrequent(): Pair<FizzBuzzRequest, Long>? =
        stats.maxByOrNull { it.value }?.toPair()
}