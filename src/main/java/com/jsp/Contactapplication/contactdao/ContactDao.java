package com.jsp.Contactapplication.contactdao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.Contactapplication.contact.Contact;
import com.jsp.Contactapplication.contactrepository.ContactRepository;

@Repository
public class ContactDao {
	
	@Autowired
	ContactRepository contactRepository;
	
	// save student
	public Contact saveContact(Contact contact) {
		return contactRepository.save(contact);
	}
	
	// get student by id
	public Contact getContactByPhonenumber(long phonenumber) {
		Optional<Contact> optional = contactRepository.findById(phonenumber);
		if(optional.isEmpty()) {
			return null;
		} else return optional.get();
	}
	// get all students
	public List<Contact> getAllContact() {
		return contactRepository.findAll();
	}
	
	// update student
	public Contact updateContact(Contact contact, long Phonenumber) {
		Contact existingcontact = getContactByPhonenumber(Phonenumber);
		if(existingcontact != null) {
			existingcontact.setFirstname(contact.getFirstname());
			existingcontact.setLastname(contact.getLastname());
			existingcontact.setAddress(contact.getAddress());
			existingcontact.setEmail(contact.getEmail());
			existingcontact.setPhonenumber(contact.getPhonenumber());
			return contactRepository.save(existingcontact);
		} else return null;
	}
	
	// delete student
	public Boolean deleteContact(long Phonenumber) {
		Optional<Contact> optional = contactRepository.findById(Phonenumber);
		if(optional.isPresent()) {
			contactRepository.delete(optional.get());
			return true;
		} else return false;
	}
}