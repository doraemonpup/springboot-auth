package dev.puppu.springboot_course.controller

import dev.puppu.springboot_course.dto.AuthRequest
import dev.puppu.springboot_course.dto.RefreshRequest
import dev.puppu.springboot_course.dto.TokenPair
import dev.puppu.springboot_course.security.AuthService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(private val authService: AuthService) {

    @PostMapping("/register")
    fun register(@Valid @RequestBody body: AuthRequest) {
        authService.register(body.email, body.password)
    }

    @PostMapping("/login")
    fun login(@RequestBody body: AuthRequest): TokenPair {
        return authService.login(body.email, body.password)
    }

    @PostMapping("/refresh")
    fun refresh(@RequestBody body: RefreshRequest): TokenPair {
        return authService.refresh(body.refreshToken)
    }
}