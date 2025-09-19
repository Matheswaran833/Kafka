package com.producer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.producer.Entity.User;
import com.producer.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService service;
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		return service.addUser(user);
	}
	
	@PutMapping("{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		user.setId(id);
	 return	service.updateUser(user);
	}
	
	
	public String deleteUser(@PathVariable Long id) {
		service.deleteUser(id);
		return "User Deleted";
	}
	
	
	
	
	
	
}
