package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Category;
import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.repositories.CategoryRepository;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategorieServiceJpa implements CategorieService{

	@Autowired
	private CategoryRepository categoryRepo;

	
	public CategorieServiceJpa(CategoryRepository categoryRepo) {
		this.categoryRepo = categoryRepo;
	}


	@Override
	public List<Category> getAllCategorys() {
		// TODO Auto-generated method stub
		return categoryRepo.findAll();
	}


	@Override
	public Optional<Category> getCategoryById(long id) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public boolean addCategory(Category category) {
		// TODO Auto-generated method stub
		return false;
	}

	
}
