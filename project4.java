package com.example.contactform.controller;

import com.example.contactform.model.Contact;
import com.example.contactform.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing contact form submissions.
 */
@RestController
@CrossOrigin(origins = "*") // allow requests from any origin
@RequestMapping("/api")     // base path for all endpoints
public class ContactController {

    private final ContactRepository contactRepository;

    @Autowired
    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    /**
     * Save a new contact submission.
     */
    @PostMapping("/contacts")
    public String saveContact(@RequestBody Contact contact) {
        contactRepository.save(contact);
        return "Contact saved successfully!";
    }

    /**
     * Retrieve all saved contacts.
     */
    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}
