package com.example.labaa1

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform