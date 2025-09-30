package org.saida.feedbackanalyzer.business;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackServiceJpa implements FeedbackService {
    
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
        return true; // Corrigé: retourne true en cas de succès
    }
    
    // Méthodes corrigées pour votre modèle Feedback
    
    /**
     * Récupère les feedbacks des X derniers jours
     */
    public List<Feedback> getFeedbacksFromLastDays(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return getAllFeedbacks().stream()
            .filter(f -> f.getDateFeedback().isAfter(cutoffDate)) // Utilise getDateFeedback()
            .collect(Collectors.toList());
    }
    
    /**
     * Calcule la note moyenne reçue par un utilisateur
     */
    public Double getAverageRatingForUser(Long userId) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getReceivedBy() != null && userId.equals(f.getReceivedBy().getId())) // Corrigé
            .mapToDouble(f -> (double) f.getRating()) // rating est un int, pas null
            .average()
            .orElse(0.0);
    }
    
    /**
     * Calcule la note moyenne donnée par un utilisateur
     */
    public Double getAverageRatingGivenByUser(Long userId) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getGivenBy() != null && userId.equals(f.getGivenBy().getId()))
            .mapToDouble(f -> (double) f.getRating())
            .average()
            .orElse(0.0);
    }
    
    /**
     * Récupère les feedbacks d'une compétence spécifique
     */
    public List<Feedback> getFeedbacksBySkill(Long skillId) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getSkill() != null && skillId.equals(f.getSkill().getId()))
            .collect(Collectors.toList());
    }
    
    /**
     * Calcule la note moyenne pour une compétence
     */
    public Double getAverageRatingForSkill(Long skillId) {
        return getFeedbacksBySkill(skillId).stream()
            .mapToDouble(f -> (double) f.getRating())
            .average()
            .orElse(0.0);
    }
    
    /**
     * Récupère les feedbacks d'une catégorie spécifique
     */
    public List<Feedback> getFeedbacksByCategory(Long categoryId) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getCategory() != null && categoryId.equals(f.getCategory().getId()))
            .collect(Collectors.toList());
    }
    
    /**
     * Calcule la note moyenne pour une catégorie
     */
    public Double getAverageRatingForCategory(Long categoryId) {
        return getFeedbacksByCategory(categoryId).stream()
            .mapToDouble(f -> (double) f.getRating())
            .average()
            .orElse(0.0);
    }
    
    /**
     * Compte les feedbacks créés ce mois-ci
     */
    public Long getFeedbacksCountThisMonth() {
        LocalDateTime startOfMonth = LocalDateTime.now().withDayOfMonth(1)
            .withHour(0).withMinute(0).withSecond(0);
        return getAllFeedbacks().stream()
            .filter(f -> f.getDateFeedback().isAfter(startOfMonth))
            .count();
    }
    
    /**
     * Récupère les feedbacks récents (limite)
     */
    public List<Feedback> getRecentFeedbacks(int limit) {
        return getAllFeedbacks().stream()
            .sorted((f1, f2) -> f2.getDateFeedback().compareTo(f1.getDateFeedback()))
            .limit(limit)
            .collect(Collectors.toList());
    }
    
    /**
     * Calcule le score global moyen de tous les feedbacks
     */
    public Double getGlobalAverageRating() {
        return getAllFeedbacks().stream()
            .mapToDouble(f -> (double) f.getRating())
            .average()
            .orElse(0.0);
    }
    
    /**
     * Compte les feedbacks par type de feedback
     */
    public Long countFeedbacksByType(org.saida.feedbackanalyzer.models.FeedbackType type) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getFeedbackType() == type)
            .count();
    }
    
    /**
     * Compte les feedbacks par statut
     */
    public Long countFeedbacksByStatus(org.saida.feedbackanalyzer.models.FeedbackStatus status) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getStatus() == status)
            .count();
    }
    
    /**
     * Récupère les feedbacks par qualité (positif, constructif, négatif)
     */
    public List<Feedback> getFeedbacksByQuality(org.saida.feedbackanalyzer.models.FeedbackQuality quality) {
        return getAllFeedbacks().stream()
            .filter(f -> f.getFeedbackQuality() == quality)
            .collect(Collectors.toList());
    }
    
    /**
     * Compte les utilisateurs actifs (ayant donné ou reçu un feedback récemment)
     */
    public Long getActiveUsersCount(int days) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(days);
        return getAllFeedbacks().stream()
            .filter(f -> f.getDateFeedback().isAfter(cutoffDate))
            .flatMap(f -> {
                // Utiliser une liste pour collecter les IDs d'utilisateurs
                java.util.List<Long> userIds = new java.util.ArrayList<>();
                if (f.getGivenBy() != null) {
                    userIds.add((long) f.getGivenBy().getId());
                }
                if (f.getReceivedBy() != null) {
                    userIds.add((long) f.getReceivedBy().getId());
                }
                return userIds.stream();
            })
            .distinct()
            .count();
    }
}