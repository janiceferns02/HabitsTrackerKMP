package org.janice.habits.other.util

import java.io.InputStream

fun getResource(path: String): InputStream =
    object{}::class.java.classLoader.getResourceAsStream(path) ?: error("Resource not found: $path")