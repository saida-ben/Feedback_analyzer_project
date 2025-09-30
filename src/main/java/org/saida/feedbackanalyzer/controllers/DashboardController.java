package org.saida.feedbackanalyzer.controllers;

import org.saida.feedbackanalyzer.business.FeedbackServiceJpa;
import org.saida.feedbackanalyzer.business.UserService;
import org.saida.feedbackanalyzer.business.SkillService;
import org.saida.feedbackanalyzer.business.TrainingServiceJpa;
import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.FeedbackType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    @Autowired
    private FeedbackServiceJpa feedbackService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private SkillService skillService;
    
    @Autowired
    private TrainingServiceJpa trainingService;

    /**
     * Statistiques générales du dashboard
     */
    @GetMapping("/general-stats")
    public ResponseEntity<Map<String, Object>> getGeneralStats() {
        Map<String, Object> stats = new HashMap<>();
        
        try {
            // Statistiques de base
            stats.put("totalEmployees", userService.getAllUsers().size());
            stats.put("totalFeedbacks", feedbackService.getAllFeedbacks().size());
            stats.put("totalSkills", skillService.getAllSkills().size());
            stats.put("totalTrainings", trainingService.getAllTraining().size());
            
            // Métriques calculées
            stats.put("averageRating", feedbackService.getGlobalAverageRating());
            stats.put("feedbacksThisMonth", feedbackService.getFeedbacksCountThisMonth());
            stats.put("activeUsers", feedbackService.getActiveUsersCount(30));
            
            // Statistiques par type de feedback (selon votre enum)
            stats.put("peerFeedbacks", countFeedbacksByType(FeedbackType.peer_to_peer));
            stats.put("managerFeedbacks", countFeedbacksByType(FeedbackType.manager_to_employee));
            stats.put("selfFeedbacks", countFeedbacksByType(FeedbackType.self_feedback));
            stats.put("customerFeedbacks", countFeedbacksByType(FeedbackType.customer_feedback));
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Erreur lors du calcul des statistiques: " + e.getMessage());
            error.put("totalEmployees", 0);
            error.put("totalFeedbacks", 0);
            error.put("totalSkills", 0);
            error.put("totalTrainings", 0);
            error.put("averageRating", 0.0);
            error.put("feedbacksThisMonth", 0);
            error.put("activeUsers", 0);
            return ResponseEntity.ok(error); // Retourner des valeurs par défaut plutôt qu'une erreur
        }
    }

    /**
     * Feedbacks récents pour le dashboard
     */
    @GetMapping("/recent-feedbacks")
    public ResponseEntity<List<Map<String, Object>>> getRecentFeedbacks(
            @RequestParam(defaultValue = "10") int limit) {
        
        try {
            List<Map<String, Object>> recentFeedbacks = feedbackService.getRecentFeedbacks(limit)
                .stream()
                .map(this::transformFeedbackForDashboard)
                .collect(Collectors.toList());
                
            return ResponseEntity.ok(recentFeedbacks);
        } catch (Exception e) {
            return ResponseEntity.ok(List.of()); // Retourner liste vide en cas d'erreur
        }
    }

    /**
     * Analyse simplifiée des compétences
     */
    @GetMapping("/skills-analysis")
    public ResponseEntity<Map<String, Object>> getSkillsAnalysis() {
        Map<String, Object> analysis = new HashMap<>();
        
        try {
            List<Map<String, Object>> skillsStats = skillService.getAllSkills().stream()
                .map(skill -> {
                    Map<String, Object> skillStat = new HashMap<>();
                    skillStat.put("id", skill.getId());
                    skillStat.put("name", skill.getName());
                    skillStat.put("averageRating", feedbackService.getAverageRatingForSkill(skill.getId()));
                    skillStat.put("feedbackCount", feedbackService.getFeedbacksBySkill(skill.getId()).size());
                    return skillStat;
                })
                .sorted((a, b) -> Double.compare(
                    (Double) b.get("averageRating"), 
                    (Double) a.get("averageRating")
                ))
                .collect(Collectors.toList());

            analysis.put("totalSkills", skillService.getAllSkills().size());
            analysis.put("topSkills", skillsStats.stream().limit(5).collect(Collectors.toList()));
            analysis.put("improvementNeeded", skillsStats.stream()
                .filter(skill -> (Double) skill.get("averageRating") < 3.0)
                .collect(Collectors.toList()));
            
            return ResponseEntity.ok(analysis);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Erreur lors de l'analyse des compétences: " + e.getMessage());
            error.put("totalSkills", 0);
            error.put("topSkills", List.of());
            error.put("improvementNeeded", List.of());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * Liste des formations (simplifiée)
     */
    @GetMapping("/training-recommendations")
    public ResponseEntity<List<Map<String, Object>>> getTrainingRecommendations() {
        try {
            List<Map<String, Object>> trainings = trainingService.getAllTraining()
                .stream()
                .map(this::transformTrainingForDashboard)
                .collect(Collectors.toList());
                
            return ResponseEntity.ok(trainings);
        } catch (Exception e) {
            return ResponseEntity.ok(List.of());
        }
    }

    /**
     * Tendances simplifiées (données mockées pour le moment)
     */
    @GetMapping("/trends")
    public ResponseEntity<Map<String, Object>> getTrends(
            @RequestParam(defaultValue = "6") int months) {
        
        Map<String, Object> trends = new HashMap<>();
        
        try {
            // Pour le moment, on retourne des données simplifiées
            trends.put("feedbackTrends", getMockFeedbackTrends());
            trends.put("ratingTrends", getMockRatingTrends());
            
            return ResponseEntity.ok(trends);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Erreur lors du calcul des tendances: " + e.getMessage());
            error.put("feedbackTrends", List.of());
            error.put("ratingTrends", List.of());
            return ResponseEntity.ok(error);
        }
    }

    /**
     * Statistiques par type de feedback
     */
    @GetMapping("/feedback-types-stats")
    public ResponseEntity<Map<String, Object>> getFeedbackTypesStats() {
        Map<String, Object> stats = new HashMap<>();
        
        try {
            stats.put("peerToPeer", countFeedbacksByType(FeedbackType.peer_to_peer));
            stats.put("managerToEmployee", countFeedbacksByType(FeedbackType.manager_to_employee));
            stats.put("selfFeedback", countFeedbacksByType(FeedbackType.self_feedback));
            stats.put("customerFeedback", countFeedbacksByType(FeedbackType.customer_feedback));
            stats.put("total", feedbackService.getAllFeedbacks().size());
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Erreur lors du calcul des statistiques par type: " + e.getMessage());
            error.put("total", 0);
            return ResponseEntity.ok(error);
        }
    }

    // === MÉTHODES UTILITAIRES ===

    private Long countFeedbacksByType(FeedbackType type) {
        try {
            return feedbackService.getAllFeedbacks().stream()
                .filter(f -> f.getFeedbackType() == type)
                .count();
        } catch (Exception e) {
            return 0L;
        }
    }

    private Map<String, Object> transformFeedbackForDashboard(Feedback feedback) {
        Map<String, Object> transformed = new HashMap<>();
        
        try {
            transformed.put("id", feedback.getId());
            transformed.put("comment", feedback.getComment() != null ? feedback.getComment() : "");
            transformed.put("rating", feedback.getRating());
            transformed.put("date", feedback.getDateFeedback());
            transformed.put("isAnonymous", feedback.isAnonymous());
            
            // Informations sur le donneur (si pas anonyme)
            if (!feedback.isAnonymous() && feedback.getGivenBy() != null) {
                transformed.put("givenByName", 
                    feedback.getGivenBy().getFirstName() + " " + feedback.getGivenBy().getLastName());
            } else {
                transformed.put("givenByName", "Anonyme");
            }
            
            // Informations sur le receveur
            if (feedback.getReceivedBy() != null) {
                transformed.put("receivedByName", 
                    feedback.getReceivedBy().getFirstName() + " " + feedback.getReceivedBy().getLastName());
            } else {
                transformed.put("receivedByName", "Non spécifié");
            }
            
            // Catégorie et compétence
            if (feedback.getCategory() != null) {
                transformed.put("category", feedback.getCategory().getName());
            } else {
                transformed.put("category", "Non catégorisé");
            }
            
            if (feedback.getSkill() != null) {
                transformed.put("skill", feedback.getSkill().getName());
            } else {
                transformed.put("skill", "Compétence générale");
            }
            
            transformed.put("type", feedback.getFeedbackType() != null ? feedback.getFeedbackType().toString() : "Non spécifié");
            transformed.put("status", feedback.getStatus() != null ? feedback.getStatus().toString() : "PENDING");
            
        } catch (Exception e) {
            // En cas d'erreur, retourner au moins les données de base
            transformed.put("id", feedback.getId());
            transformed.put("comment", "Erreur de chargement");
            transformed.put("rating", 0);
            transformed.put("error", e.getMessage());
        }
        
        return transformed;
    }

    private Map<String, Object> transformTrainingForDashboard(org.saida.feedbackanalyzer.models.TrainingRecommendation training) {
        Map<String, Object> transformed = new HashMap<>();
        
        try {
            transformed.put("id", training.getId());
            // Ajoutez d'autres champs selon votre modèle TrainingRecommendation
            // transformed.put("name", training.getName());
            // transformed.put("status", training.getStatus());
            transformed.put("description", "Formation recommandée"); // Placeholder
            
        } catch (Exception e) {
            transformed.put("error", e.getMessage());
        }
        
        return transformed;
    }

    // Données mockées pour les tendances (à remplacer par de vraies données plus tard)
    private List<Map<String, Object>> getMockFeedbackTrends() {
        return List.of(
            Map.of("month", "Jan", "count", 45),
            Map.of("month", "Feb", "count", 52),
            Map.of("month", "Mar", "count", 48),
            Map.of("month", "Apr", "count", 61),
            Map.of("month", "May", "count", 55),
            Map.of("month", "Jun", "count", 67)
        );
    }

    private List<Map<String, Object>> getMockRatingTrends() {
        return List.of(
            Map.of("month", "Jan", "average", 3.8),
            Map.of("month", "Feb", "average", 3.9),
            Map.of("month", "Mar", "average", 3.7),
            Map.of("month", "Apr", "average", 4.1),
            Map.of("month", "May", "average", 4.0),
            Map.of("month", "Jun", "average", 4.2)
        );
    }
}