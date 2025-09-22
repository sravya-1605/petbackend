package com.example.Repositories;

import com.example.Entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository   // optional but recommended for clarity
public interface ContactRepo extends JpaRepository<Contact,Long> {
}
