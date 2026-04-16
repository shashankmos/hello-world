package io.myapplication.data.repository

import io.myapplication.data.datasource.HelloDataSource
import io.myapplication.domain.model.Greeting
import io.myapplication.domain.repository.HelloRepository


class HelloRepositoryImpl(
    private val dataSource: HelloDataSource
) : HelloRepository {

    override fun getGreeting(): Greeting {
        val message = dataSource.fetchGreeting()
        return Greeting(message)
    }
}