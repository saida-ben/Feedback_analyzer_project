package org.saida.feedbackanalyzer.controllers;

import java.util.List;

import org.saida.feedbackanalyzer.business.SkillService;
import org.saida.feedbackanalyzer.models.Skill;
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
@RequestMapping("/api/skills")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class SkillController {

	@Autowired
	private SkillService service;
	
	public SkillController() {}
	
	@GetMapping
	public List<Skill> feedbacks() {
		return service.getAllSkills();
	}
	
	@PostMapping
	public ResponseEntity<Skill> add(@RequestBody Skill s){
		service.addSkill(s);
		ResponseEntity<Skill> response = ResponseEntity.ok(s);
		return response;
		
	}

}
