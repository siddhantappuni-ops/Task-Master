package com.mycomp.taskmaster.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.mycomp.taskmaster.model.TaskMasterError;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ExceptionHandler {
	
	@org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    public ResponseEntity<TaskMasterError> handleGenericException(Exception ex) {
		System.out.println(ex.getMessage());
		log.info(ex.getMessage());
        TaskMasterError exception = new TaskMasterError(
            "10001", 
            "This is a generic Exception", 
            HttpStatus.INTERNAL_SERVER_ERROR
        );

        // Use the HttpStatus from the exception explicitly
        return new ResponseEntity<>(exception, HttpStatus.INTERNAL_SERVER_ERROR);
    }
	
	@org.springframework.web.bind.annotation.ExceptionHandler(TaskMasterException.class)
	public ResponseEntity<TaskMasterError> handleTaskMasterException(TaskMasterException ex){
		TaskMasterError response = new TaskMasterError(ex.getCode(), ex.getMessage(), ex.getHttpStatus());
		return new ResponseEntity<TaskMasterError>(response, HttpStatus.OK);
	}
}
