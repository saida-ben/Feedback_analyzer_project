package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Category;
import org.saida.feedbackanalyzer.models.Feedback;

public interface CategorieService {

	public List<Category> getAllCategorys();
	public Optional<Category> getCategoryById(long id);
	public boolean addCategory(Category category);
	
}
