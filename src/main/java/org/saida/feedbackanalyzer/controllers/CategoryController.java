package org.saida.feedbackanalyzer.controllers;

import java.util.List;

import org.saida.feedbackanalyzer.business.CategorieService;
import org.saida.feedbackanalyzer.models.Category;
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
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class CategoryController {

	@Autowired
	private CategorieService service;
	
	public CategoryController() {}
	
	@GetMapping
	public List<Category> feedbacks() {
		return service.getAllCategorys();
	}

	@PostMapping
	public ResponseEntity<Category> add(@RequestBody Category category){
		service.addCategory(category);
		ResponseEntity<Category> response = ResponseEntity.ok(category);
		return response;
		
	}
}
