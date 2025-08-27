package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.saida.feedbackanalyzer.models.User;
import org.saida.feedbackanalyzer.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceJpa implements UserService{

	@Autowired
	private UserRepository userRepo;

	
	public UserServiceJpa(UserRepository userRepo) {
		this.userRepo = userRepo;
	}


	@Override
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}


	@Override
	public Optional<User> getUserById(int id) {
		return userRepo.findById(id);
	}

	@Autowired
	private PasswordEncoder passwordEncoder;

	public User addUser(User user) {
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    return userRepo.save(user);
	}

	@Override
	public User authenticate(String email, String password) {
	    User user = userRepo.findByEmail(email);
	    if (user != null && passwordEncoder.matches(password, user.getPassword())) {
	        return user;
	    }
	    return null;
	}

	@Override
	public Set<String> getUserPermissions(User user) {
	    if (user == null || user.getRole() == null || user.getRole().getPermissions() == null) {
	        return Set.of();
	    }
	    return user.getRole().getPermissions()
	            .stream()
	            .map(p -> p.getName())
	            .collect(java.util.stream.Collectors.toSet());
	}	
	

	@Override
	public UserDetails loadUserByUsername(String email) {
		return null;
	    
	}


	@Override
	public User findByEmail(String email) {
		return userRepo.findByEmail(email);
	}

	
}
