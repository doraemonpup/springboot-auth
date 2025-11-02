package dev.puppu.springboot_course.dto

import dev.puppu.springboot_course.model.Note
import java.time.Instant

data class NoteRequest(
    val id: String?,
    val title: String,
    val content: String,
    val color: Long
)

data class NoteResponse(
    val id: String,
    val title: String,
    val content: String,
    val color: Long,
    val createdAt: Instant
)

fun Note.toResponse(): NoteResponse {
    return NoteResponse(
        id = id.toHexString(),
        title = title,
        content = content,
        color = color,
        createdAt = createdAt
    )
}