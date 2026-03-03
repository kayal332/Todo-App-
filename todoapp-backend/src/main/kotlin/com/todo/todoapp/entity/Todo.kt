package com.todo.todoapp.entity

import jakarta.persistence.*
@Entity
@Table(name = "todos")
data class Todo(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val title: String = "",
    val description: String = "",

    @Enumerated(EnumType.STRING)
    var status: TodoStatus = TodoStatus.TODO,

    @ManyToOne
    @JoinColumn(name = "user_id")
    var assignedUser: User? = null
)
