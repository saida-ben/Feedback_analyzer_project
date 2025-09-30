// FeedbackService.java
package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;
import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.FeedbackType;
import org.saida.feedbackanalyzer.models.FeedbackStatus;
import org.saida.feedbackanalyzer.models.FeedbackQuality;

public interface FeedbackService {
    // Méthodes existantes
    List<Feedback> getAllFeedbacks();
    Optional<Feedback> getFeedbackById(long id);
    boolean addFeedback(Feedback feedback);
    
    // Nouvelles méthodes pour le dashboard
    List<Feedback> getFeedbacksFromLastDays(int days);
    Double getAverageRatingForUser(Long userId);
    Double getAverageRatingGivenByUser(Long userId);
    List<Feedback> getFeedbacksBySkill(Long skillId);
    Double getAverageRatingForSkill(Long skillId);
    List<Feedback> getFeedbacksByCategory(Long categoryId);
    Double getAverageRatingForCategory(Long categoryId);
    Long getFeedbacksCountThisMonth();
    List<Feedback> getRecentFeedbacks(int limit);
    Double getGlobalAverageRating();
    Long countFeedbacksByType(FeedbackType type);
    Long countFeedbacksByStatus(FeedbackStatus status);
    List<Feedback> getFeedbacksByQuality(FeedbackQuality quality);
    Long getActiveUsersCount(int days);
}