package com.jsp.Contactapplication.contact;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="contact")
public class Contact {
	
     @Column(name="Firstname")
     private String Firstname;
     
     @Column(name="Lastname")
     private String Lastname;
     
     
     @Column(name="Address")
     private String Address;
     
     
	 @Column(name="Email")
     private String Email;
	 
	 @Id
     @Column(name="Phonenumber")
     private long Phonenumber;
	 
	 
     public String getFirstname() {
		return Firstname;
	}
	 public void setFirstname(String firstname) {
		 this.Firstname = firstname;
	 }
	 public String getLastname() {
		 return Lastname;
	 }
	 public void setLastname(String lastname) {
		 this.Lastname = lastname;
	 }
	 public String getAddress() {
			return Address;
		}
		 public void setAddress(String address) {
			 this.Address = address;
		 }
		 public String getEmail() {
			 return Email;
		 }
		 public void setEmail(String email) {
			 this.Email = email;
		 }
		 public long getPhonenumber() {
			 return Phonenumber;
		 }
		 public void setPhonenumber(long phonenumber) {
			 this.Phonenumber = phonenumber;
		 }
     
}
