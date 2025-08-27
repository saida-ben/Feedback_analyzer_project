package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.saida.feedbackanalyzer.models.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserService {

	public List<User> getAllUsers();
	public Optional<User> getUserById(int id);
	public User addUser(User user);
	public User authenticate(String email, String password);
	public Set<String> getUserPermissions(User user);
	public UserDetails loadUserByUsername(String username);
	public User findByEmail(String email);
}
