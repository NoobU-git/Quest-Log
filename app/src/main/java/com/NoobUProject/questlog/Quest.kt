package com.NoobUProject.questlog

data class Quest(
    val id: Int,
    val title: String,
    val isImportant: Boolean,
    val isUrgent: Boolean,
    val deadline: Long,
    val deadlineText: String
)
