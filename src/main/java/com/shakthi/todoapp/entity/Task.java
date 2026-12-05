package com.shakthi.todoapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import com.shakthi.todoapp.enums.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
public class Task {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Task title cannot be empty")
	@Size(max = 150, message = "Task title cannot exceed 150 characters")
	@Column(nullable = false, length = 150)
	private String title;

	@NotBlank(message = "Task description cannot be empty")
	@Size(max = 500, message = "Task description cannot exceed 500 characters")
	@Column(nullable = false, length = 500)
	private String description;

	@NotNull(message = "Task status cannot be null")
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TaskStatus status = TaskStatus.NOT_STARTED;
	
	//non-argument constructor
	public Task() {
		
	}
	
	//parameterized constructor
	public Task(String title, String description) {
		
		this.title=title;
		this.description=description;
		
	}
	
	
	//Getters
	public Long getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
		
	}
	
	public String getDescription() {
		return description;
	}
	
	public TaskStatus getStatus() {
		return status;
	}
	
	
	//Setters
	public void setTitle(String title) {
		this.title = title;
		
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public void setStatus(TaskStatus status) {
		this.status = status;
	}
	
}
