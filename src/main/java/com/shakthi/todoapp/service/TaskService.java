package com.shakthi.todoapp.service;

import org.springframework.stereotype.Service;

import com.shakthi.todoapp.repository.TaskRepository;
import com.shakthi.todoapp.entity.Task;
import com.shakthi.todoapp.exception.ResourceNotFoundException;

import com.shakthi.todoapp.dto.TaskRequestDTO;
import com.shakthi.todoapp.dto.TaskResponseDTO;
import com.shakthi.todoapp.mapper.TaskMapper;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	private final TaskMapper taskMapper;
	
	
	public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
	    this.taskRepository = taskRepository;
	    this.taskMapper = taskMapper;
	}
	
	// Create
	public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {

	    Task task = taskMapper.toEntity(requestDTO);

	    Task savedTask = taskRepository.save(task);

	    return taskMapper.toResponseDTO(savedTask);
	}
	
	public List<TaskResponseDTO> getAllTasks() {

	    return taskRepository.findAll()
	        .stream()
	        .map(taskMapper::toResponseDTO)
	        .toList();
	}
	
	//GetTaskByID
	public TaskResponseDTO getTaskById(Long id) {

	    Task task = taskRepository.findById(id)
	            .orElseThrow(() ->
	                new ResourceNotFoundException(
	                    "Task not found with ID: " + id
	                )
	            );

	    return taskMapper.toResponseDTO(task);
	}
	
	//UpdateTask
	public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO) {

		Task existingTask = taskRepository.findById(id)
		        .orElseThrow(() ->
		            new ResourceNotFoundException(
		                "Task not found with ID: " + id
		            )
		        );

		Task updatedTask = taskMapper.toEntity(requestDTO);

		existingTask.setTitle(updatedTask.getTitle());
		existingTask.setDescription(updatedTask.getDescription());
		existingTask.setStatus(updatedTask.getStatus());

		Task savedTask = taskRepository.save(existingTask);

		return taskMapper.toResponseDTO(savedTask);
	}
	
	//DeleteTask
	public void deleteTask(Long id) {

	    Task task = taskRepository.findById(id)
	            .orElseThrow(() ->
	                new ResourceNotFoundException(
	                    "Task not found with ID: " + id
	                )
	            );

	    taskRepository.delete(task);
	}

}
