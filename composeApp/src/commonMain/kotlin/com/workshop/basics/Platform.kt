package com.workshop.basics

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform