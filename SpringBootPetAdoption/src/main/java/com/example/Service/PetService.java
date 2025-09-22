package com.example.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Entities.Pet;
import com.example.Repositories.PetRepo;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {
    
    @Autowired
    private PetRepo petRepository;
    
    // Create a new pet
    public Pet savePet(Pet pet) {
        return petRepository.save(pet);
    }
    
    // Get all pets
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }
    
    // Get pet by ID
    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }
    
    // Update pet
    public Pet updatePet(Long id, Pet petDetails) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        
        pet.setName(petDetails.getName());
        pet.setSpecies(petDetails.getSpecies());
        pet.setBreed(petDetails.getBreed());
        pet.setAge(petDetails.getAge());
        pet.setDescription(petDetails.getDescription());
        pet.setImageUrl(petDetails.getImageUrl());
        pet.setStatus(petDetails.getStatus());
        
        return petRepository.save(pet);
    }
    
    // Delete pet
    public void deletePet(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        petRepository.delete(pet);
    }
    
    // Get pets by species
    public List<Pet> getPetsBySpecies(String species) {
        return petRepository.findBySpecies(species);
    }
    
    // Get available pets for adoption
    public List<Pet> getAvailablePets() {
        return petRepository.findAvailablePets();
    }
    
    // Search pets by name
    public List<Pet> searchPetsByName(String name) {
        return petRepository.findByNameContainingIgnoreCase(name);
    }
    
    // Search pets by breed
    public List<Pet> searchPetsByBreed(String breed) {
        return petRepository.findByBreedContainingIgnoreCase(breed);
    }
    
    // Get pets by age range
    public List<Pet> getPetsByAgeRange(Integer minAge, Integer maxAge) {
        return petRepository.findByAgeBetween(minAge, maxAge);
    }
    
    // Search pets with multiple criteria
    public List<Pet> searchPets(String species, Pet.AdoptionStatus status, 
                               Integer minAge, Integer maxAge, String searchTerm) {
        return petRepository.findPetsByCriteria(species, status, minAge, maxAge, searchTerm);
    }
    
    // Update pet adoption status
    public Pet updatePetStatus(Long id, Pet.AdoptionStatus status) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found with id: " + id));
        
        pet.setStatus(status);
        return petRepository.save(pet);
    }
}