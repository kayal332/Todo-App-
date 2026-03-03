package com.todo.todoapp.controller

import com.todo.todoapp.service.TodoService
import com.todo.todoapp.dto.Request.TodoRequestdto
import com.todo.todoapp.dto.Request.TodoUpdatedto
import com.todo.todoapp.dto.Response.TodoResponsedto
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*
import jakarta.validation.Valid


@RestController
@RequestMapping("/todos")
class TodoController(private val todoService: TodoService) {


    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    fun createTodo( @Valid @RequestBody dto: TodoRequestdto): TodoResponsedto {
        return todoService.createTodo(dto)
    }


    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/user/{userId}")
    fun getTodosByUser(@PathVariable userId: Long): List<TodoResponsedto> {
        return todoService.getTodosByUser(userId)
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    fun getMyTodos(): List<TodoResponsedto> {
        return todoService.getMyTodos()
    }


    //  ADMIN ONLY
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    fun deleteTodo(@PathVariable id: Long): ResponseEntity<Map<String, String>> {

        todoService.deleteTodo(id)

        return ResponseEntity.ok(
            mapOf("message" to "Todo deleted successfully")
        )
    }



    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @PutMapping
    fun updateStatus(@Valid@RequestBody dto: TodoUpdatedto): TodoResponsedto {
        return todoService.updateStatus(dto)
    }
}
