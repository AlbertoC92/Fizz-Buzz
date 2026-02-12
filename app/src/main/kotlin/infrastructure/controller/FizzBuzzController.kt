package org.example.app.infrastructure.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import org.example.app.application.usecase.FizzBuzzUseCase
import org.example.app.domain.FizzBuzzRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
@Tag(name = "FizzBuzz", description = "Number transformation and statistics")
class FizzBuzzController(private val useCase: FizzBuzzUseCase) {

    @Operation(
        summary = "FizzBuzz sequence",
        description = "Returns a list from 1 to the limit, replacing multiples of int1 and int2 with their respective strings."
    )
    @GetMapping("/fizz-buzz")
    fun compute(
        @Parameter(description = "First divider") @RequestParam int1: Int,
        @Parameter(description = "Second divider") @RequestParam int2: Int,
        @Parameter(description = "Sequence limit") @RequestParam limit: Int,
        @Parameter(description = "String for multiples of int1") @RequestParam str1: String,
        @Parameter(description = "String for multiples of int2") @RequestParam str2: String
    ): List<String> {
        return useCase.execute(FizzBuzzRequest(int1, int2, limit, str1, str2))
    }

    @Operation(
        summary = "Gets the usage statistics",
        description = "Returns the parameters of the most frequent request and its number of hits."
    )
    @GetMapping("/statistics")
    fun getStats() = useCase.getStats()?.let {
        mapOf(
            "parameters" to it.first,
            "hits" to it.second
        )
    } ?: mapOf("message" to "There are no recorded statistics.")
}