package ru.yandex.architectureproject.domain

import kotlinx.coroutines.delay
import ru.yandex.architectureproject.data.repository.TaskRepository
import kotlin.time.Duration.Companion.seconds

class CompleteTaskUseCase(
    private val repository: TaskRepository,
) {
    suspend operator fun invoke(taskId: Int) {
        repository.completeTask(taskId)
        delay(DELAY_FROM_DELETE)
        repository.deleteTask(taskId)
    }

    companion object{
        private val DELAY_FROM_DELETE = 1.seconds
    }
}
