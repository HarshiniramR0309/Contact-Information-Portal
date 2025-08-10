package com.jsp.Contactapplication.webcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.jsp.Contactapplication.contact.Contact;
import com.jsp.Contactapplication.contactservice.ContactService;
import com.jsp.Contactapplication.responsestructure.ResponseStructure;


@Controller
public class WebController {
	
		@Autowired
		ContactService contactService;		
		
		// get Contact by id
		@GetMapping("/viewcon/{Phonenumber}")
		public String getContactByPhonenumber(@PathVariable long Phonenumber, Model model) {	
			ResponseStructure<Contact> rs = contactService.getContactByPhonenum(Phonenumber);
			Contact con = rs.getData();
			model.addAttribute("conobj", con);
			return "ContactView";
		}
		
		// get all students
		@GetMapping("/")
		public String getallContact(Model model){
			ResponseStructure<List<Contact>> rs = contactService.getAllContact();
			List<Contact> conlist = rs.getData();
			model.addAttribute("conlistobj", conlist);
			return "ContactViewAll";
		}
		
		// show student Form first run1
		@GetMapping("/conform")
		public String showContactForm(@ModelAttribute("contact") Contact contact) {			
			return "ContactForm";
		}
		
		// add student
		@PostMapping("/addcon")
		public String addContact(@ModelAttribute("contact") Contact contact,Model model){
			contactService.saveContact(contact);
			getallContact(model);
			return "ContactViewAll";
		}
		
		// Show update form page
		@GetMapping("/editcon/{Phonenumber}")
		public String showUpdateForm(@PathVariable long Phonenumber, Model model) {	
		ResponseStructure<Contact> rs = contactService.getContactByPhonenum(Phonenumber);
		    Contact con = rs.getData();
			model.addAttribute("conobj", con);
			return "ContactUpdate";
		}
		
		// update student
		@PostMapping("/updatecon")
		public String updateContact(@ModelAttribute("contact") Contact contact,Model model){
			contactService.updateContact(contact, contact.getPhonenumber());
			
			getallContact(model);
			return "ContactViewAll";
		}
		
		// delete student
		@GetMapping("/deletecon/{Phonenumber}")
		public String deleteContact(@PathVariable long Phonenumber, Model model){
			contactService.deleteContact(Phonenumber);
			getallContact(model);
			return "ContactViewAll";
		}	
		
		
		
		
	}