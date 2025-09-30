package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.TrainingRecommendation;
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
		return trainingRepo.findAll();
	}


	@Override
	public Optional<TrainingRecommendation> getTrainingById(long id) {
		return trainingRepo.findById(id);
	}


	@Override
	public boolean addTraining(TrainingRecommendation tc) {
	    trainingRepo.save(tc);
	    return true; // Retourner true en cas de succès
	}


	
	
	
}
