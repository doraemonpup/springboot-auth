package dev.puppu.springboot_auth.dto

data class TokenPair(
    val accessToken: String,
    val refreshToken: String
)
