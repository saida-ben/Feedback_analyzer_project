package org.saida.feedbackanalyzer.controllers;

import org.saida.feedbackanalyzer.business.UserDetailsImpl;
import org.saida.feedbackanalyzer.models.LoginRequest;
import org.saida.feedbackanalyzer.payload.response.JwtResponse;
import org.saida.feedbackanalyzer.repositories.RoleRepository;
import org.saida.feedbackanalyzer.repositories.UserRepository;
import org.saida.feedbackanalyzer.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;



@CrossOrigin(origins ="http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired(required=false)
	AuthenticationManager authenticationManager;
	@Autowired
	UserRepository userRepository;
	@Autowired
	RoleRepository roleRepository;
	@Autowired(required=false)
	PasswordEncoder encoder;
	@Autowired(required=false)
	JwtUtils jwtUtils;
	//@jakarta.validation.Valid
	
	@PostMapping("/signin")
	public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
		
		Authentication authentication = authenticationManager.authenticate(
			    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String jwt = jwtUtils.generateJwtToken(authentication);
		
		UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
		
		String role = userDetails.getAuthorities().iterator().next().getAuthority();

		return ResponseEntity.ok(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), role));	}
	
	

}
