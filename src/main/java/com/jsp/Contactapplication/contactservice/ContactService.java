package com.jsp.Contactapplication.contactservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.jsp.Contactapplication.contact.Contact;
import com.jsp.Contactapplication.contactdao.ContactDao;
import com.jsp.Contactapplication.responsestructure.ResponseStructure;


@Service
public class ContactService {
	
		
		@Autowired
		ContactDao contactdao;
		
//		save contact
		public ResponseStructure<Contact> saveContact(Contact contact){
			ResponseStructure<Contact> responseStructure = new ResponseStructure<Contact>();
			Contact contact1 = contactdao.saveContact(contact);
			if(contact1 != null) {
				responseStructure.setData(contact1);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("contact saved successfully");
			} else {
				responseStructure.setData(null);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("contact has failed to save");
			}
			return responseStructure;
		}
		
//		get contact by id
		public ResponseStructure<Contact> getContactByPhonenum(long Phonenumber){
			ResponseStructure<Contact> responseStructure = new ResponseStructure<Contact>();
			Contact contact = contactdao.getContactByPhonenumber(Phonenumber);
			if(contact != null) {
				responseStructure.setData(contact);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("Contact got by Phonenumber");
				System.out.println(responseStructure.getMessage());
			} else {
				responseStructure.setData(null);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("Contact don't exists");
			}
			return responseStructure;
		}
		
//		get all contact
		public ResponseStructure<List<Contact>> getAllContact(){
			ResponseStructure<List<Contact>> responseStructure = new ResponseStructure<List<Contact>>();
			List<Contact> contact = contactdao.getAllContact();
			if(contact.size() > 0) {
				responseStructure.setData(contact);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("Here are the list of all Students");
			} else {
				responseStructure.setData(null);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("No Contact record exists in database");
			}
			return responseStructure;
		}
		
//		update student
		public ResponseStructure<Contact> updateContact(Contact contact, Long Phonenumber){
			ResponseStructure<Contact> responseStructure = new ResponseStructure<Contact>();
			Contact contact1 = contactdao.updateContact(contact, Phonenumber);
			if(contact1 != null) {
				responseStructure.setData(contact1);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("Contact updated successfully");
			} else {
				responseStructure.setData(null);
				responseStructure.setStatusCode(HttpStatus.CREATED.value());
				responseStructure.setMessage("Contact don't exists");
			}
			return responseStructure;
		}
		
//		delete student
		public ResponseStructure<String> deleteContact(long phonenumber){
			ResponseStructure<String> responseStructure = new ResponseStructure<String>();
			boolean isTrue = contactdao.deleteContact(phonenumber);
			if(isTrue) {
				responseStructure.setData("Contact selected");
				responseStructure.setStatusCode(HttpStatus.OK.value());
				responseStructure.setMessage("Contact deleted successfully");
			} else {
				responseStructure.setData("Contact not selected");
				responseStructure.setStatusCode(HttpStatus.OK.value());
				responseStructure.setMessage("Contact has failed to get delete");
			}
			return responseStructure;
		}
	}
