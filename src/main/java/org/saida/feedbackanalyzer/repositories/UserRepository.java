package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer>{

	User findByEmail(String email);
}
