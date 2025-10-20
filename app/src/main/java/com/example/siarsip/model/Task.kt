package com.example.siarsip.model

data class Task(
    val id: Int,
    var title: String,
    var course: String,
    var description: String,
    var isPublic: Boolean,
    var taskType: String,
    var link: String,
    val views: Int,
    val timestamp: String
)