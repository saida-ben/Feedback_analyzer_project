package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackServiceJpa implements FeedbackService{

	@Autowired
	private FeedbackRepository feedbackRepo;

	
	public FeedbackServiceJpa(FeedbackRepository feedbackRepo) {
		this.feedbackRepo = feedbackRepo;
	}

	@Override
	public List<Feedback> getAllFeedbacks() {
		return feedbackRepo.findAll();
	}

	@Override
	public Optional<Feedback> getFeedbackById(long id) {
		return feedbackRepo.findById(id);
	}

	@Override
	public boolean addFeedback(Feedback feedback) {
		feedbackRepo.save(feedback);
		return false;
	}
	
	
}
