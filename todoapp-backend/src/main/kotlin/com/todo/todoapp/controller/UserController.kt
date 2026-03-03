package com.todo.todoapp.controller

import com.todo.todoapp.service.UserService
import com.todo.todoapp.dto.Request.UserRequestdto
import com.todo.todoapp.dto.Response.UserResponsedto
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
class UserController(private val userService: UserService) {


    @PostMapping
    fun createUser(@Valid @RequestBody dto: UserRequestdto): UserResponsedto {


        return userService.createUser(dto)
    }


    @GetMapping
    fun getAllUsers(): List<UserResponsedto> {
        return userService.getAllUsers()
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: Long): ResponseEntity<Map<String, String>> {

        userService.deleteUser(id)

        return ResponseEntity.ok(
            mapOf("message" to "User deleted successfully")
        )
    }
    @GetMapping("/role")
    fun getUsers(): List<UserResponsedto> {
        return userService.getUsers()
    }

    @GetMapping("/username/{username}")
    fun getUserByUsername(@PathVariable username: String): UserResponsedto {
        return userService.getUserByUsername(username)
    }
}
