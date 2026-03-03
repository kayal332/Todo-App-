package com.todo.todoapp.Security

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.util.*
import javax.crypto.SecretKey

@Component
class JwtUtil {


    private val SECRET_STRING = "your_very_long_and_secure_static_secret_key_1234567890"


    private val secretKey: SecretKey = Keys.hmacShaKeyFor(SECRET_STRING.toByteArray())


    private val expirationMs = 1000 * 60 * 60

    fun generateToken(username: String, role: String): String {
        return Jwts.builder()
            .setSubject(username)
            .claim("role", role)
            .setIssuedAt(Date())
            .setExpiration(Date(System.currentTimeMillis() + expirationMs))
            .signWith(secretKey, SignatureAlgorithm.HS256) // Explicitly set algorithm
            .compact()
    }

    fun extractUsername(token: String): String {
        return getClaims(token).subject
    }

    fun extractRole(token: String): String {
        return getClaims(token)["role"].toString()
    }

    fun validateToken(token: String): Boolean {
        return try {
            val claims = getClaims(token)

            !claims.expiration.before(Date())
        } catch (ex: Exception) {
            println("Token validation failed: ${ex.message}")
            false
        }
    }

    private fun getClaims(token: String): Claims {

        return Jwts.parserBuilder()
            .setSigningKey(secretKey)
            .build()
            .parseClaimsJws(token)
            .body
    }
}