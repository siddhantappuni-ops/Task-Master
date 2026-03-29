package com.mycomp.taskmaster.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycomp.taskmaster.model.Tasks;
import com.mycomp.taskmaster.services.TaskServiceImpl;

@RestController
@RequestMapping("/task-master/users/me/tasks")
public class TaskController {

    private TaskServiceImpl taskService;
    
    public TaskController(TaskServiceImpl taskService){
    	this.taskService = taskService;    
    	}
    

    @GetMapping
    public ResponseEntity<List<Tasks>> getAllTasks(Authentication authentication) {
        if(authentication.isAuthenticated()){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return taskService.getAllTasks(userDetails.getUsername());
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> addTasks(@RequestBody List<Tasks> tasksList, Authentication authentication){
        if(authentication.isAuthenticated()) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return taskService.addTasks(userDetails.getUsername(), tasksList);
        }
        return new ResponseEntity<>("Please enter Username and Password",HttpStatus.UNAUTHORIZED);
    }

    @DeleteMapping("/{projectName}")
    public ResponseEntity<String> deleteTaskByTitle(@PathVariable String projectName, Authentication authentication){
        if(authentication.isAuthenticated()){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return taskService.deleteTaskByTitle(projectName, userDetails.getUsername());
        }
        return new ResponseEntity<>("Please enter Username and Password",HttpStatus.UNAUTHORIZED);
    }

    @PutMapping
    public ResponseEntity<String> updateTask(@RequestBody Tasks tasks, Authentication authentication){
        if(authentication.isAuthenticated()){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return taskService.updateTask(tasks, userDetails.getUsername());
        }
        return new ResponseEntity<>("Please enter Username and Password",HttpStatus.UNAUTHORIZED);
    }

}
