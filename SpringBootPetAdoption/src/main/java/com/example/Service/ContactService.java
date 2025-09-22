package com.example.Service;

import com.example.Entities.Contact;
import com.example.Repositories.ContactRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service   // 👈 very important
public class ContactService {

    @Autowired
    private ContactRepo contactRepository;

    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

    public Iterable<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}