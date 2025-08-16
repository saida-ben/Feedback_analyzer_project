package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.TrainingRecommendation;

public interface TrainingService {

	public List<TrainingRecommendation> getAllTraining();
	public Optional<TrainingRecommendation> getTrainingById(long id);
	public boolean addTraining(TrainingRecommendation tc);
	
}
