package org.example.app.domain.repository

import org.example.app.domain.FizzBuzzRequest

interface StatisticsRepository {

    fun save(request: FizzBuzzRequest)
    fun findMostFrequent(): Pair<FizzBuzzRequest, Long>?
}