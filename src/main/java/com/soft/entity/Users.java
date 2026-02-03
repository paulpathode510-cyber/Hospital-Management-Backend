package com.soft.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class Users {
	
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(nullable = false)
	    private String name;

	    @Column(unique = true, nullable = false)
	    private String email;

	    @Column(nullable = false)
	    private String password;

	    @Column(nullable = false)
	    private String address;
	    @Column(nullable = false)
	    private int age;
	    
	    @Column(nullable = false)
	    private String languagePreference;
	    
	    @Column(nullable = false)
	    private String gender;

	    //Role Based Access
	    @Column(nullable = false)
	    private String role;
	    
	    public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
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

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}

		public String getLanguagePreference() {
			return languagePreference;
		}

		public void setLanguagePreference(String languagePreference) {
			this.languagePreference = languagePreference;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public String getMobileNumber() {
			return mobileNumber;
		}

		public void setMobileNumber(String mobileNumber) {
			this.mobileNumber = mobileNumber;
		}

		public LocalDateTime getCreationTime() {
			return creationTime;
		}

		public void setCreationTime(LocalDateTime creationTime) {
			this.creationTime = creationTime;
		}

		@Column(nullable = false)
	    private String mobileNumber;
	    
		@Column(updatable = false)
		private LocalDateTime creationTime;

		public Users(Integer id, String name, String email, String password, String address, int age,
				String languagePreference, String gender, String role, String mobileNumber,
				LocalDateTime creationTime) {
			this.id = id;
			this.name = name;
			this.email = email;
			this.password = password;
			this.address = address;
			this.age = age;
			this.languagePreference = languagePreference;
			this.gender = gender;
			this.role = role;
			this.mobileNumber = mobileNumber;
			this.creationTime = creationTime;
		}

		public Users() {
		
		}
		
		
		
		

}
