package com.task.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.model.Task;
import com.task.repository.TaskRepository;

@Service
public class TaskService {
	
	
	private final TaskRepository repository;
	
	public TaskService(TaskRepository repository)
	{
		this.repository=repository;
	}
	
	public Task createTask(String title,String description,boolean iscomplete,LocalDateTime date)
	{
		return repository.save(new Task(title, description, iscomplete, date));
	}
	
	public List<Task> getAlltask()
	{
		return repository.findAll();
	}
	
	public Task updateTask(int id,String title,String description,boolean isComplete,LocalDateTime duedate)
	{
		Task task=repository.findById(id).orElse(null);
		if(task==null)
		{
			return null;
		}
		
		task.setTitle(title);
		task.setDescription(description);
		task.setIscomplete(isComplete);
		task.setDuedate(duedate);
		
		return repository.save(task);
	}
	public void deleteTask(int id)
	{
		repository.deleteById(id);
	}
	
	
	
	
	

}
