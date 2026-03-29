package com.mycomp.taskmaster.servicesinterfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mycomp.taskmaster.model.Tasks;

public interface TaskService {
	ResponseEntity<List<Tasks>> getAllTasks(String userName);
	ResponseEntity<String> addTasks(String userName, List<Tasks> tasksList);
	ResponseEntity<String> deleteTaskByTitle(String titleName, String userName);
	ResponseEntity<String> updateTask(Tasks tasks, String username);
}
