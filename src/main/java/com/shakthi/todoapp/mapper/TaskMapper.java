package com.shakthi.todoapp.mapper;

import org.springframework.stereotype.Component;

import com.shakthi.todoapp.entity.Task;
import com.shakthi.todoapp.dto.TaskRequestDTO;
import com.shakthi.todoapp.dto.TaskResponseDTO;

@Component
public class TaskMapper {

    // Request DTO → Entity
    public Task toEntity(TaskRequestDTO dto) {

        Task task = new Task(
            dto.getTitle(),
            dto.getDescription()
        );

        task.setStatus(dto.getStatus());

        return task;
    }

    // Entity → Response DTO
    public TaskResponseDTO toResponseDTO(Task task) {

        return new TaskResponseDTO(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus()
        );
    }
}