package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long>{

}
