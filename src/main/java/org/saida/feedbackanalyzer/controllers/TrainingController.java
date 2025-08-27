package org.saida.feedbackanalyzer.controllers;

import java.util.List;

import org.saida.feedbackanalyzer.business.TrainingService;
import org.saida.feedbackanalyzer.models.TrainingRecommendation;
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
@RequestMapping("/api/trainings")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class TrainingController {

	@Autowired
	private TrainingService service;
	
	public TrainingController() {}
	
	@GetMapping
	public List<TrainingRecommendation> feedbacks() {
		return service.getAllTraining();
	}
	
	@PostMapping
	public ResponseEntity<TrainingRecommendation> add(@RequestBody TrainingRecommendation tc){
		service.addTraining(tc);
		ResponseEntity<TrainingRecommendation> response = ResponseEntity.ok(tc);
		return response;
		
	}
}
