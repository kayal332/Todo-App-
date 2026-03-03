package com.todo.todoapp.controller

import com.todo.todoapp.Security.JwtUtil
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.web.bind.annotation.*

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val token: String
)

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val jwtUtil: JwtUtil
) {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): LoginResponse {

        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(
                request.username,
                request.password
            )
        )

        val role = authentication.authorities
            .firstOrNull()
            ?.authority
            ?: throw RuntimeException("Role not found")

        val token = jwtUtil.generateToken(authentication.name, role)

        return LoginResponse(token)
    }
}