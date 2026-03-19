package com.smart.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name="USER")
public class User {

@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private int id;

@NotBlank(message="Name is required")
@Size(min=2,max=20,message="2 to 20 characters are allowed")
private String name;

@Column(unique=true)
@NotBlank(message="Email is required")
@Email(message="Invalid email format")
private String email;

@NotBlank(message="Password is required")
@Size(min=5,message="Password must be at least 5 characters")
private String password;

private String role;
private boolean enabled;
private String imageUrl;

@Column(length=500)
@Size(max=500,message="About must be less than 500 characters")
private String about;

@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
private List<Contact> contacts = new ArrayList<>();


public List<Contact> getContacts() {
	return contacts;
}

public void setContacts(List<Contact> contacts) {
	this.contacts = contacts;
}

public User() {
	super();
}

public int getId() {
	return id;
}

public void setId(int id) {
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

public String getRole() {
	return role;
}

public void setRole(String role) {
	this.role = role;
}

public boolean isEnabled() {
	return enabled;
}

public void setEnabled(boolean enabled) {
	this.enabled = enabled;
}

public String getImageUrl() {
	return imageUrl;
}

public void setImageUrl(String imageUrl) {
	this.imageUrl = imageUrl;
}

public String getAbout() {
	return about;
}

public void setAbout(String about) {
	this.about = about;
}

@Override
public String toString() {
	return "User [id=" + id + ", name=" + name + ", email=" + email + "]";
}

}