package com.jsp.Contactapplication.contactrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Contactapplication.contact.Contact;

public interface ContactRepository  extends JpaRepository<Contact, Long> {
	}