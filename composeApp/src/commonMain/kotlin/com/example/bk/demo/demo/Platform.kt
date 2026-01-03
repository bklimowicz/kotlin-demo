package com.example.bk.demo.demo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform