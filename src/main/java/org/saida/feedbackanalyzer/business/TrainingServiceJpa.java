package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.TrainingRecommendation;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.saida.feedbackanalyzer.repositories.TrainingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrainingServiceJpa implements TrainingService{

	@Autowired
	private TrainingRepository trainingRepo;

	
	public TrainingServiceJpa(TrainingRepository trainingRepo) {
		this.trainingRepo = trainingRepo;
	}


	@Override
	public List<TrainingRecommendation> getAllTraining() {
		// TODO Auto-generated method stub
		return trainingRepo.findAll();
	}


	@Override
	public Optional<TrainingRecommendation> getTrainingById(long id) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public boolean addTraining(TrainingRecommendation tc) {
		// TODO Auto-generated method stub
		return false;
	}

	
	
	
}
