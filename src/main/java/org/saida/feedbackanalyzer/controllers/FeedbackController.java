package org.saida.feedbackanalyzer.controllers;

import java.util.List;

import org.saida.feedbackanalyzer.business.FeedbackService;
import org.saida.feedbackanalyzer.models.Feedback;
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
@RequestMapping("/api/feedbacks")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class FeedbackController {

	@Autowired
	private FeedbackService service;
	
	public FeedbackController() {}
	
	@GetMapping
	public List<Feedback> feedbacks() {
		return service.getAllFeedbacks();
	}
	
	@PostMapping
	public ResponseEntity<Feedback> add(@RequestBody Feedback f){
		service.addFeedback(f);
		ResponseEntity<Feedback> response = ResponseEntity.ok(f);
		return response;
		
	}
}
