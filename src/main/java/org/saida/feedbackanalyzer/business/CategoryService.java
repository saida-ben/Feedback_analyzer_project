package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;
import org.saida.feedbackanalyzer.models.Category;
import org.saida.feedbackanalyzer.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepo;
    
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }
    
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepo.findById(id);
    }
    
    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }
}