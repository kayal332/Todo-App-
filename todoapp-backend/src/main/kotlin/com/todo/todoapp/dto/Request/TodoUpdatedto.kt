package com.todo.todoapp.dto.Request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class TodoUpdatedto(
    @field:NotNull(message = "Todo id is required")
    val id: Long,

    @field:NotBlank(message = "Status is required")
    val status: String
)
