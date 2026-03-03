package com.todo.todoapp.service

import com.todo.todoapp.dto.Request.UserRequestdto
import com.todo.todoapp.dto.Response.UserResponsedto
import com.todo.todoapp.entity.Role
import com.todo.todoapp.mapper.UserMapper
import com.todo.todoapp.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

@Service
@Transactional
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    fun createUser(dto: UserRequestdto): UserResponsedto {

        if (userRepository.findByUsername(dto.username) != null) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "Username already exists"
            )
        }

        val encodedPassword = passwordEncoder.encode(dto.password)

        val user = UserMapper.toEntity(dto, encodedPassword)

        val savedUser = userRepository.save(user)

        return UserMapper.toResponse(savedUser)
    }
    fun deleteUser(id: Long) {

        val user = userRepository.findById(id)
            .orElseThrow {
                ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
                )
            }

        userRepository.delete(user)
    }


    fun getUserByUsername(username: String): UserResponsedto {

        val user = userRepository.findByUsername(username)
            ?: throw ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found"
            )

        return UserMapper.toResponse(user)
    }

    fun getUsers(): List<UserResponsedto> {
        val users = userRepository.findByRole(Role.USER)
        return users.map { UserMapper.toResponse(it) }
    }
    fun getAllUsers(): List<UserResponsedto> {
        val users = userRepository.findAll()
        return users.map { UserMapper.toResponse(it) }
    }
}
