package com.soft.dto;

public class RequestUserRegistrationDTO {

	    private String name;
	    private String email;
	    private String password;
	    private String phoneNumber;
	    private String address;
	    private String gender;
	    private String languagePreference;
	    private Integer age;
	   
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

	    // Only used for registration, never for response
	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public String getPhoneNumber() {
	        return phoneNumber;
	    }

	    public void setPhoneNumber(String phoneNumber) {
	        this.phoneNumber = phoneNumber;
	    }

	    public String getAddress() {
	        return address;
	    }

	    public void setAddress(String address) {
	        this.address = address;
	    }

	    public String getGender() {
	        return gender;
	    }

	    public void setGender(String gender) {
	        this.gender = gender;
	    }

		public String getLanguagePreference() {
			return languagePreference;
		}

		public void setLanguagePreference(String languagePreference) {
			this.languagePreference = languagePreference;
		}

		public Integer getAge() {
			return age;
		}

		public void setAge(Integer age) {
			this.age = age;
		}
	    
	    

   }



