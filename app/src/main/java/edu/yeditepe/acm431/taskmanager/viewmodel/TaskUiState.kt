package edu.yeditepe.acm431.taskmanager.viewmodel

import edu.yeditepe.acm431.taskmanager.data.Task

/**
 * PROVIDED UI STATE – use this class as supplied.
 */
data class TaskUiState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true
)
