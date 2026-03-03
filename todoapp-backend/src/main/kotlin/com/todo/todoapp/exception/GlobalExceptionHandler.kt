package com.todo.todoapp.exception
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.server.ResponseStatusException

@RestControllerAdvice
class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        ex: MethodArgumentNotValidException
    ): ResponseEntity<Map<String, String?>> {

        val errors = ex.bindingResult.fieldErrors
            .associate { it.field to it.defaultMessage }

        return ResponseEntity(errors, HttpStatus.BAD_REQUEST)
    }


    @ExceptionHandler(ResponseStatusException::class)
    fun handleResponseStatusException(
        ex: ResponseStatusException
    ): ResponseEntity<Map<String, String?>> {

        val errorResponse = mapOf(
            "error" to ex.reason
        )

        return ResponseEntity(errorResponse, ex.statusCode)
    }


    @ExceptionHandler(Exception::class)
    fun handleGenericException(
        ex: Exception
    ): ResponseEntity<Map<String, String>> {

        val errorResponse = mapOf(
            "error" to "Something went wrong"
        )

        return ResponseEntity(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}
