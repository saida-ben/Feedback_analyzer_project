package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;

public interface FeedbackService {

	public List<Feedback> getAllFeedbacks();
	public Optional<Feedback> getFeedbackById(long id);
	public boolean addFeedback(Feedback feedback);
	
}
