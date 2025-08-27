package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Category;
import org.saida.feedbackanalyzer.repositories.CategoryRepository;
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
		return categoryRepo.findAll();
	}


	@Override
	public Optional<Category> getCategoryById(long id) {
		return categoryRepo.findById(id);
	}


	@Override
	public boolean addCategory(Category category) {
		categoryRepo.save(category);
		return false;
	}

	
}
