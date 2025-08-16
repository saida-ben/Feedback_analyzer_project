package org.saida.feedbackanalyzer.business;

import java.util.List;
import java.util.Optional;

import org.saida.feedbackanalyzer.models.Feedback;
import org.saida.feedbackanalyzer.models.User;
import org.saida.feedbackanalyzer.repositories.FeedbackRepository;
import org.saida.feedbackanalyzer.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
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
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}


	@Override
	public Optional<User> getUserById(long id) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public boolean addUser(User user) {
		// TODO Auto-generated method stub
		return false;
	}
	
	
}
