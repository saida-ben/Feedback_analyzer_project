package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.TrainingRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingRepository extends JpaRepository<TrainingRecommendation, Long>{

}
