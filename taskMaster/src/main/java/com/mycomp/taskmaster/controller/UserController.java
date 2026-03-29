package com.mycomp.taskmaster.controller;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mycomp.taskmaster.model.UserData;
import com.mycomp.taskmaster.model.Users;
import com.mycomp.taskmaster.services.UserService;

@RestController
@RequestMapping("/task-master")
public class UserController {

    private UserService userService;
    
    public UserController(UserService userService) {
    	this.userService = userService;
    }

    // This endpoint is not secured
    @GetMapping("/home")
    public ResponseEntity<String> accessHome(){
        return new ResponseEntity<>("Welcome to Home Page", HttpStatus.OK);
    }

    // It will display data of all the Users

//    Please access these endpoints by entering
//            Username: Test_User6
//            Password: tst@123
//    or else YOU CAN CREATE A NEW USER


    @GetMapping("/users")
    public ResponseEntity<List<Users>> getAllUsers(Authentication authentication){
    	
        if(authentication.isAuthenticated())
            return userService.getAllUsers(authentication);
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // This endpoint will get the User by it's initials of the username
    @GetMapping("/user")
    public ResponseEntity<List<Users>> getUsersByUser_nameContaining(
    		@RequestParam(required = false, name = "userName") 
    		String userName, 
    		Authentication authentication)
    {
        if(authentication.isAuthenticated())
            return  userService.getUser(userName);
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // This endpoint will get the details of currently logged-in user
    @GetMapping("/users/me")
    public ResponseEntity<Users> getMyDetails(Authentication authentication){
        if(authentication.isAuthenticated()) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return userService.getMyDetails(userDetails.getUsername());
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // This endpoint will add the user and this endpoint is also not secured so that anyone can access it i.e. can create user.
    @PostMapping("/users")
    public ResponseEntity<String> addUser(@RequestBody Users user){
        return userService.addUser(user);
    }

    // This endpoint will delete the user by finding it's username
    @DeleteMapping("/users/{userName}")
    public ResponseEntity<String> deleteUser(@PathVariable String userName, Authentication authentication){
        if(authentication.isAuthenticated()) {
            return userService.deleteUser(userName);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    // This endpoint will delete the current logged-in user
    @DeleteMapping("/users/me")
    public ResponseEntity<String> deleteMe(Authentication authentication){
        if(authentication.isAuthenticated()) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            return userService.deleteMe(userDetails.getUsername());
        }
        return new ResponseEntity<>("You don't have access to this  URL",HttpStatus.UNAUTHORIZED);
    }

    @PatchMapping("/users/me")
    public ResponseEntity<String> updatePersonalDetails(@RequestBody UserData userData, Authentication authentication){

        if(authentication.isAuthenticated()){
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            System.out.println("User: " + userDetails.getUsername());
            System.out.println("Authorities: " + userDetails.getAuthorities());
            return userService.updatePersonalDetails(userData, userDetails.getUsername());
        }
        return new ResponseEntity<>("Please Log-in with your UserName and Password",HttpStatus.UNAUTHORIZED);

    }
}
