package dev.puppu.springboot_course.dto

data class AuthRequest(
    val email: String,
    val password: String
)

data class RefreshRequest(
    val refreshToken: String
)
