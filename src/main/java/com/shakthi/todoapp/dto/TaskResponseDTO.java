package com.shakthi.todoapp.dto;

import com.shakthi.todoapp.enums.TaskStatus;

public class TaskResponseDTO {

	private Long id;
	private String title;
	private String description;
	private TaskStatus status;

	public TaskResponseDTO(
	        Long id,
	        String title,
	        String description,
	        TaskStatus status) {

	    this.id = id;
	    this.title = title;
	    this.description = description;
	    this.status = status;
	}
	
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
	
}
