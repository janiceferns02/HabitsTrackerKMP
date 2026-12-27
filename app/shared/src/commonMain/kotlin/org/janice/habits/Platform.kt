package org.janice.habits

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
