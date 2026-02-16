package com.task.controller;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.task.model.Task;
import com.task.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {
	
	private final TaskService service;
	
	public TaskController(TaskService service)
	{
		this.service=service;
	}
	@GetMapping("/ping")
	public String ping()
	{
		return "OK";
	}
	
	@PostMapping("/task")
	public ResponseEntity<Task>createTask(@RequestParam String title,
										  @RequestParam String description,
										  @RequestParam boolean isComplete,
										  @RequestParam LocalDateTime duedate)
	{
		Task createdTask = service.createTask(title, description, isComplete, duedate);
		return new ResponseEntity<Task>(createdTask,HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Task>>getAllTask()
	{
		List<Task> tasks= service.getAlltask();
		return ResponseEntity.ok(tasks);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Task>updateTask(@PathVariable int id,
			                              @RequestParam String title,
			                              @RequestParam String descriString,
			                              @RequestParam boolean iscomplete,
			                              @RequestParam LocalDateTime duDateTime
			                              )
	{
		Task updatedTask=service.updateTask(id, title, descriString, iscomplete, duDateTime);
				if(updatedTask==null)
				{
					return ResponseEntity.notFound().build();
				}
		return ResponseEntity.ok(updatedTask);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable int id)
	{
		Task task =service.updateTask(id, null, null, false, null);
				if(task==null)
				{
					return ResponseEntity.notFound().build();
				}
		service.deleteTask(id);
		
		return ResponseEntity.noContent().build();
	}
	
	

}
