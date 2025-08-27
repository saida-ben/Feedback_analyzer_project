package org.saida.feedbackanalyzer.models;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="users")
public class User {

	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY )
	private int id;
	private String firstName; 
	private String lastName; 
	
	@Column(unique = true, nullable = false)
	private String email; 
	private String password; 
	private LocalDate dateJoined; 
	
	
	@ManyToOne
	@JoinColumn(name="role_id")
	private Role role; 
	

	
	@ManyToOne
	@JoinColumn(name="team_id")
	private Team team;

	public User() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	public User(int id, String firstName, String lastName, String email, String password, LocalDate dateJoined,
			Role role, Department department, Team team) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.dateJoined = dateJoined;
		this.role = role;
		this.team = team;
	}




	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public LocalDate getDateJoined() {
		return dateJoined;
	}

	public void setDateJoined(LocalDate dateJoined) {
		this.dateJoined = dateJoined;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}


	public Team getTeam() {
		return team;
	}

	public void setTeam(Team team) {
		this.team = team;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", password=" + password + ", dateJoined=" + dateJoined + ", role=" + role + ", team=" + team + "]";
	}




	public User orElseThrow(Object object) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
}
