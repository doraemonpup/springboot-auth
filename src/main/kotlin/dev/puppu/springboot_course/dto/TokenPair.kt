package dev.puppu.springboot_course.dto

data class TokenPair(
    val accessToken: String,
    val refreshToken: String
)
