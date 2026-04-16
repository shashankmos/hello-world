package io.myapplication.domain.repository

import io.myapplication.domain.model.Greeting

interface HelloRepository {
    fun getGreeting(): Greeting
}