package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.User;

public interface UserService {

	public List<User> getAllUsers();
	public Optional<User> getUserById(long id);
	public boolean addUser(User user);
	
}
