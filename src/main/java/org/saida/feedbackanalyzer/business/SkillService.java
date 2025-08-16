package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.Skill;

public interface SkillService {

	public List<Skill> getAllSkills();
	public Optional<Skill> getSkillById(long id);
	public boolean addSkill(Skill skill);
	
}
