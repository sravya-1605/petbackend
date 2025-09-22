package com.example.Controller;

import com.example.Entities.Contact;
import com.example.Service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacts")   // 👈 This matches your Postman URL
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping
    public Contact createContact(@RequestBody Contact contact) {
        return contactService.saveContact(contact);
    }

    // optional - to check all saved contacts
    @GetMapping
    public Iterable<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }
}