package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.entity.User;
import com.user.service.UserService;

@RestController          // it is used to mark the class as a RestAPI controller/ it is the combination of @Controller and @Responsebody.Automatically it converts java objects to JSON.
@RequestMapping("/user")// defines the base url for all end points in the controller
public class UserController {
	
	@Autowired          // it injects the objects into the class/it allows the class to call methods
	UserService userService;
	
	
	@PostMapping("/create")
	public User createUser(@RequestBody User user) { //@RequestBody: it converts JSON request data into a entity object
		
		return userService.createUser(user);
	}
	
	@GetMapping("/getUser/{id}")
	public User getUserById(@PathVariable Long id) {  // @PathVariable: reads values from the url path
		
		return userService.getUserById(id);
	}
	
	@GetMapping("/allUsers")
	public List<User> getAllUsers(){
		
		return userService.getAllUsers();
	}
	
	@PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
    	
    	return userService.updateUser(id, user);
    }
    
	@DeleteMapping("/delete/{id}")
    void deleteUser(@PathVariable Long id) {
    	userService.deleteUser(id);
    }

}
