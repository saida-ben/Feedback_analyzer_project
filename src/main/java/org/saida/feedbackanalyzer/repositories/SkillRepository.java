package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.Skill;
import org.saida.feedbackanalyzer.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillRepository extends JpaRepository<Skill, Long>{

}
