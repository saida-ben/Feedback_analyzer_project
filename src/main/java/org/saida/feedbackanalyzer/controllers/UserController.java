package org.saida.feedbackanalyzer.controllers;

import java.util.List;


import org.saida.feedbackanalyzer.business.UserService;
import org.saida.feedbackanalyzer.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class UserController {

	@Autowired
	private UserService service;
	
	
	public UserController() {}
	
	@GetMapping("")
	public List<User> feedbacks() {
		return service.getAllUsers();
	}
	
	@PostMapping("")
	public ResponseEntity<User> add(@RequestBody User user){
		service.addUser(user);
		ResponseEntity<User> response = ResponseEntity.ok(user);
		return response;
		
	}
	

}
