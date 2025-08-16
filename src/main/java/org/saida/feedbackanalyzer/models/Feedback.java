package org.saida.feedbackanalyzer.models;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "feedback")
public class Feedback {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
    private String comment;

    private int rating; 

    private LocalDateTime dateFeedback = LocalDateTime.now();
    private String context;

    
    @ManyToOne
    @JoinColumn(name = "training_recommendation_id")
    private TrainingRecommendation trainingRecommendation;
    
    @Enumerated(EnumType.STRING)
    private FeedbackStatus status = FeedbackStatus.PENDING;
    
    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Category category;
    
    @ManyToOne
    @JoinColumn(name = "skill_id")
    private Skill skill;
    
    @ManyToOne(optional = true)
    @JoinColumn(name = "givenUser_id")
    private User givenBy;
    
    @ManyToOne
    @JoinColumn(name = "receivedUser_id")
    private User receivedBy;
    
    private boolean isAnonymous = true; 

    @Enumerated(EnumType.STRING)
    private FeedbackType feedbackType; // PEER, MANAGER, SELF, CLIENT

    @Enumerated(EnumType.STRING)
    private FeedbackQuality feedbackQuality; // Positif / Constructif / Négatif

    @Enumerated(EnumType.STRING)
    private Priority priority; // Faible / Moyenne / Haute

    @Enumerated(EnumType.STRING)
    private Visibility visibility = Visibility.PRIVATE;
    
    private String strengths;      // Points forts
    private String improvements;   // Axes d’amélioration
    
    
    public Feedback() {
		// TODO Auto-generated constructor stub
	}


	public Feedback(String comment, int rating, LocalDateTime dateFeedback, String context, User user,
			TrainingRecommendation trainingRecommendation, FeedbackStatus status, Category category, Skill skill,
			User givenBy, User receivedBy, boolean isAnonymous, FeedbackType feedbackType,
			FeedbackQuality feedbackQuality, Priority priority, Visibility visibility, String strengths,
			String improvements) {
		this.comment = comment;
		this.rating = rating;
		this.dateFeedback = dateFeedback;
		this.context = context;
		this.trainingRecommendation = trainingRecommendation;
		this.status = status;
		this.category = category;
		this.skill = skill;
		this.givenBy = givenBy;
		this.receivedBy = receivedBy;
		this.isAnonymous = isAnonymous;
		this.feedbackType = feedbackType;
		this.feedbackQuality = feedbackQuality;
		this.priority = priority;
		this.visibility = visibility;
		this.strengths = strengths;
		this.improvements = improvements;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getComment() {
		return comment;
	}


	public void setComment(String comment) {
		this.comment = comment;
	}


	public int getRating() {
		return rating;
	}


	public void setRating(int rating) {
		this.rating = rating;
	}


	public LocalDateTime getDateFeedback() {
		return dateFeedback;
	}


	public void setDateFeedback(LocalDateTime dateFeedback) {
		this.dateFeedback = dateFeedback;
	}


	public String getContext() {
		return context;
	}


	public void setContext(String context) {
		this.context = context;
	}



	public TrainingRecommendation getTrainingRecommendation() {
		return trainingRecommendation;
	}


	public void setTrainingRecommendation(TrainingRecommendation trainingRecommendation) {
		this.trainingRecommendation = trainingRecommendation;
	}


	public FeedbackStatus getStatus() {
		return status;
	}


	public void setStatus(FeedbackStatus status) {
		this.status = status;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}


	public Skill getSkill() {
		return skill;
	}


	public void setSkill(Skill skill) {
		this.skill = skill;
	}


	public User getGivenBy() {
		return givenBy;
	}


	public void setGivenBy(User givenBy) {
		this.givenBy = givenBy;
	}


	public User getReceivedBy() {
		return receivedBy;
	}


	public void setReceivedBy(User receivedBy) {
		this.receivedBy = receivedBy;
	}


	public boolean isAnonymous() {
		return isAnonymous;
	}


	public void setAnonymous(boolean isAnonymous) {
		this.isAnonymous = isAnonymous;
	}


	public FeedbackType getFeedbackType() {
		return feedbackType;
	}


	public void setFeedbackType(FeedbackType feedbackType) {
		this.feedbackType = feedbackType;
	}


	public FeedbackQuality getFeedbackQuality() {
		return feedbackQuality;
	}


	public void setFeedbackQuality(FeedbackQuality feedbackQuality) {
		this.feedbackQuality = feedbackQuality;
	}


	public Priority getPriority() {
		return priority;
	}


	public void setPriority(Priority priority) {
		this.priority = priority;
	}


	public Visibility getVisibility() {
		return visibility;
	}


	public void setVisibility(Visibility visibility) {
		this.visibility = visibility;
	}


	public String getStrengths() {
		return strengths;
	}


	public void setStrengths(String strengths) {
		this.strengths = strengths;
	}


	public String getImprovements() {
		return improvements;
	}


	public void setImprovements(String improvements) {
		this.improvements = improvements;
	}


	@Override
	public String toString() {
		return "Feedback [id=" + id + ", comment=" + comment + ", rating=" + rating + ", dateFeedback=" + dateFeedback
				+ ", context=" + context + " , trainingRecommendation=" + trainingRecommendation
				+ ", status=" + status + ", category=" + category + ", skill=" + skill + ", givenBy=" + givenBy
				+ ", receivedBy=" + receivedBy + ", isAnonymous=" + isAnonymous + ", feedbackType=" + feedbackType
				+ ", feedbackQuality=" + feedbackQuality + ", priority=" + priority + ", visibility=" + visibility
				+ ", strengths=" + strengths + ", improvements=" + improvements + "]";
	}
 
    
}