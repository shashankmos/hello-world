package io.myapplication.domain.usecase

import io.myapplication.domain.model.Greeting
import io.myapplication.domain.repository.HelloRepository

class GetGreetingUseCase(private val repository: HelloRepository) {
    fun execute(): Greeting {
        return repository.getGreeting()
    }
}