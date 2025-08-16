package org.saida.feedbackanalyzer.models;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "training_recommendation")
public class TrainingRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;   // Sujet de la formation
    private String description;
    private String level;     // Débutant / Intermédiaire / Avancé

    public TrainingRecommendation() {
		// TODO Auto-generated constructor stub
	}

	public TrainingRecommendation(Long id, String subject, String description, String level) {
		super();
		this.id = id;
		this.subject = subject;
		this.description = description;
		this.level = level;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	@Override
	public String toString() {
		return "TrainingRecommendation [id=" + id + ", subject=" + subject + ", description=" + description + ", level="
				+ level + "]";
	}
    
    

}
