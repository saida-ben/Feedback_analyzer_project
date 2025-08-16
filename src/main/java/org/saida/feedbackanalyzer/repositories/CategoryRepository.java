package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.Category;
import org.saida.feedbackanalyzer.models.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
