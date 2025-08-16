package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.Skill;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.saida.feedbackanalyzer.repositories.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SkillServiceJpa implements SkillService{

	@Autowired
	private SkillRepository skillRepo;

	
	public SkillServiceJpa(SkillRepository skillRepo) {
		this.skillRepo = skillRepo;
	}


	@Override
	public List<Skill> getAllSkills() {
		return skillRepo.findAll();
	}

    @Override
    public Optional<Skill> getSkillById(long id) {
        return skillRepo.findById(id);
    }

    @Override
    public boolean addSkill(Skill skill) {
        if (skill == null) return false;
        skillRepo.save(skill);
        return true;
    }



		
	
}
