package com.example.waterintake

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform