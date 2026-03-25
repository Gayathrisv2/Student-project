package com.example.Student.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_admin")
public class UserAdmin {

	@Id
	@Column(name = "username")
	private String username;

	@Column(name = "password")
	private String password;

	private String Sequence;
	private String Status;

	public String getSequence() {
		return Sequence;
	}

	public void setSequence(String sequence) {
		Sequence = sequence;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	public UserAdmin orElseThrow(Object object) {
		// TODO Auto-generated method stub
		return null;
	}
}
