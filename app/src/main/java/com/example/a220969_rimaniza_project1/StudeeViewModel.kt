package com.example.a220969_rimaniza_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class StudyNote(val id: Int, val subjectId: Int, val title: String, val content: String)

class StudeeViewModel : ViewModel() {

    // PROFILE AND SEMESTER SETTINGS
    var profileName by mutableStateOf("Hanis")
        private set
    var matricNumber by mutableStateOf("A220969")
        private set
    var programme by mutableStateOf("Computer Science")
        private set
    var semester by mutableStateOf(1)
        private set
    var currentWeek by mutableStateOf(3)
        private set

    fun updateProfile(name: String, matric: String, course: String) {
        if (name.isNotBlank() && matric.isNotBlank() && course.isNotBlank()) {
            profileName = name.trim()
            matricNumber = matric.trim()
            programme = course.trim()
        }
    }

    var totalSemesterWeeks by mutableStateOf(12)
        private set

    fun updateSemester(semester: Int, week: Int, totalWeeks: Int = totalSemesterWeeks) {
        if (semester in 1..8 && totalWeeks in 12..14 && week in 1..totalWeeks) {
            totalSemesterWeeks = totalWeeks
            this.semester = semester
            currentWeek = week
        }
    }


    // TASK MANAGEMENT
    var tasks by mutableStateOf(
        listOf(
            StudyTask(
                taskName = "Mobile Programming",
                taskDescription = "Prepare Lab 1 presentation",
                dueDate = "09-10-2026",
                dueTime = "08:00"
            ),
            StudyTask(
                taskName = "Cloud Computing",
                taskDescription = "Review lecture notes",
                dueDate = "11-11-2026",
                dueTime = "13:00"
            )
        )
    )
        private set

    private val completedTasks = mutableStateMapOf<Int, Boolean>()

    fun isCompleted(index: Int): Boolean {
        return completedTasks[index] == true
    }

    val completedCount: Int
        get() = tasks.indices.count { isCompleted(it) }

    fun toggleCompleted(index: Int) {
        if (index in tasks.indices) {
            completedTasks[index] = !isCompleted(index)
        }
    }

    fun addTask(
        name: String,
        description: String,
        dueDate: String = "",
        dueTime: String = ""
    ) {
        if (name.isNotBlank()) {
            tasks = tasks + StudyTask(
                taskName = name.trim(),
                taskDescription = description.trim(),
                dueDate = dueDate,
                dueTime = dueTime
            )
        }
    }

    fun updateTask(
        index: Int,
        name: String,
        description: String,
        dueDate: String,
        dueTime: String
    ) {
        if (index in tasks.indices && name.isNotBlank()) {
            tasks = tasks.toMutableList().apply {
                this[index] = StudyTask(
                    taskName = name.trim(),
                    taskDescription = description.trim(),
                    dueDate = dueDate,
                    dueTime = dueTime
                )
            }
        }
    }

    fun deleteTask(index: Int) {
        if (index !in tasks.indices) return

        val previousCompleted = tasks.indices
            .map { isCompleted(it) }

        tasks = tasks.toMutableList().apply {
            removeAt(index)
        }

        completedTasks.clear()

        previousCompleted.forEachIndexed { oldIndex, done ->
            if (oldIndex != index && done) {
                val newIndex = if (oldIndex > index) {
                    oldIndex - 1
                } else {
                    oldIndex
                }
                completedTasks[newIndex] = true
            }
        }
    }

    // SUBJECT TASK PROGRESS
    fun getSubjectTaskCount(subjectName: String): Int {
        return tasks.count {
            it.taskName.trim().equals(subjectName.trim(), ignoreCase = true)
        }
    }

    fun getSubjectCompletedCount(subjectName: String): Int {
        return tasks.indices.count { index ->
            tasks[index].taskName.trim().equals(subjectName.trim(), ignoreCase = true) &&
                    isCompleted(index)
        }
    }

    fun getSubjectProgress(subjectName: String): Float {
        val total = getSubjectTaskCount(subjectName)
        val completed = getSubjectCompletedCount(subjectName)
        return if (total > 0) completed.toFloat() / total else 0f
    }

    // SUBJECT MANAGEMENT
    var subjects by mutableStateOf(
        listOf(
            StudySubject("TTTM2213", "Mobile Programming"),
            StudySubject("TTTK2113", "Cloud Computing"),
            StudySubject("TTTW2103", "Secure Programming")
        )
    )
        private set

    // STUDY NOTES
    private var subjectIds by mutableStateOf(subjects.indices.toList())
    private var nextSubjectId = subjects.size
    private var nextNoteId = 2
    var notes by mutableStateOf(
        listOf(
            StudyNote(
                id = 0,
                subjectId = 0,
                title = "Jetpack Compose",
                content = "A modern UI toolkit for building native Android applications using Kotlin and composable functions."
            ),
            StudyNote(
                id = 1,
                subjectId = 0,
                title = "State Management",
                content = "remember retains values during recomposition, while mutableStateOf allows Compose to observe state changes and update the UI."
            )
        )
    )
        private set

    fun subjectId(index: Int): Int = subjectIds.getOrNull(index) ?: -1
    fun subjectForId(id: Int): StudySubject? = subjects.getOrNull(subjectIds.indexOf(id))
    fun notesForSubject(id: Int) = notes.filter { it.subjectId == id }
    fun addNote(subjectId: Int, title: String, content: String) {
        if (subjectForId(subjectId) != null && title.isNotBlank() && content.isNotBlank()) {
            notes = notes + StudyNote(nextNoteId++, subjectId, title.trim(), content.trim())
        }
    }
    fun updateNote(id: Int, title: String, content: String) {
        if (title.isNotBlank() && content.isNotBlank()) {
            notes = notes.map { if (it.id == id) it.copy(title = title.trim(), content = content.trim()) else it }
        }
    }
    fun deleteNote(id: Int) { notes = notes.filterNot { it.id == id } }

    fun addSubject(code: String, name: String) {
        if (code.isNotBlank() && name.isNotBlank()) {
            subjects = subjects + StudySubject(code.trim(), name.trim())
            subjectIds = subjectIds + nextSubjectId++
        }
    }

    fun updateSubject(index: Int, code: String, name: String) {
        if (index in subjects.indices && code.isNotBlank() && name.isNotBlank()) {
            subjects = subjects.toMutableList().apply {
                this[index] = StudySubject(code.trim(), name.trim())
            }
        }
    }

    fun deleteSubject(index: Int) {
        if (index in subjects.indices) {
            val id = subjectId(index)
            notes = notes.filterNot { it.subjectId == id }
            subjectIds = subjectIds.toMutableList().apply { removeAt(index) }
            subjects = subjects.toMutableList().apply { removeAt(index) }
        }
    }

    // TIMETABLE MANAGEMENT
    var classes by mutableStateOf(
        listOf(
            ClassSchedule("Mon", "TTTM2213", "Mobile Programming", "09:00", "11:00", "Computer Lab 1"),
            ClassSchedule("Mon", "TTTK2113", "Cloud Computing", "14:00", "16:00", "Lecture Hall 2"),
            ClassSchedule("Tue", "TTTW2103", "Secure Programming", "10:00", "12:00", "Computer Lab 2")
        )
    )
        private set

    fun addClass(day: String, code: String, name: String, start: String, end: String, location: String) {
        if (code.isNotBlank() && name.isNotBlank() && start.isNotBlank() && end.isNotBlank() && location.isNotBlank()) {
            classes = classes + ClassSchedule(day, code.trim(), name.trim(), start.trim(), end.trim(), location.trim())
        }
    }

    fun updateClass(index: Int, day: String, code: String, name: String, start: String, end: String, location: String) {
        if (index in classes.indices) {
            classes = classes.toMutableList().apply {
                this[index] = ClassSchedule(day, code.trim(), name.trim(), start.trim(), end.trim(), location.trim())
            }
        }
    }

    fun deleteClass(index: Int) {
        if (index in classes.indices) {
            classes = classes.toMutableList().apply { removeAt(index) }
        }
    }
}
