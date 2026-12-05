package com.shakthi.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shakthi.todoapp.entity.Task;


public interface TaskRepository extends JpaRepository<Task, Long> {

	
}
