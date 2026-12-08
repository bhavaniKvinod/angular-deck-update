package com.htc.jobportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class Token {
	@Id
	@GeneratedValue
	private Long id;
	public Token() {
		super();
	}

	/*
	 * @Lob
	 * 
	 * @Column(columnDefinition = "TEXT")
	 */
	private String jwttoken;
	public String getJwttoken() {
		return jwttoken;
	}

	public void setJwttoken(String jwttoken) {
		this.jwttoken = jwttoken;
	}

	private boolean isRevoked;
	private boolean isExpired;
	
	public Token(String token, boolean isReovked, boolean isExpired, User user) {
		super();
		token = token;
		this.isRevoked = isReovked;
		this.isExpired=isExpired;
		this.user = user;
	}

	@Override
	public String toString() {
		return "Token [id=" + id + ", Token=" + jwttoken + ", isRevoked=" + isRevoked + ", isExpired=" + isExpired + ", user="
				+ user + "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public boolean isRevoked() {
		return isRevoked;
	}

	public void setReovked(boolean isRevoked) {
		this.isRevoked = isRevoked;
	}

	public boolean isExpired() {
		return isExpired;
	}

	public void setExpired(boolean isExpired) {
		this.isExpired = isExpired;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@ManyToOne
	@JoinColumn(name = "userid")
	private User user;

}
