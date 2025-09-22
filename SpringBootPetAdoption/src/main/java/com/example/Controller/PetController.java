package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Entities.Pet;
import com.example.Service.PetService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin(origins = "http://localhost:5173") // Allow requests from Vite dev server
public class PetController {
    
    @Autowired
    private PetService petService;
    
    // Create new pet
    @PostMapping
    public ResponseEntity<Pet> createPet(@RequestBody Pet pet) {
        try {
            Pet savedPet = petService.savePet(pet);
            return ResponseEntity.ok(savedPet);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Get all pets
    @GetMapping
    public ResponseEntity<List<Pet>> getAllPets() {
        List<Pet> pets = petService.getAllPets();
        return ResponseEntity.ok(pets);
    }
    
    // Get pet by ID
    @GetMapping("/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable Long id) {
        Optional<Pet> pet = petService.getPetById(id);
        return pet.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    // Update pet
    @PutMapping("/{id}")
    public ResponseEntity<Pet> updatePet(@PathVariable Long id, @RequestBody Pet petDetails) {
        try {
            Pet updatedPet = petService.updatePet(id, petDetails);
            return ResponseEntity.ok(updatedPet);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Delete pet
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePet(@PathVariable Long id) {
        try {
            petService.deletePet(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Get available pets for adoption
    @GetMapping("/available")
    public ResponseEntity<List<Pet>> getAvailablePets() {
        List<Pet> availablePets = petService.getAvailablePets();
        return ResponseEntity.ok(availablePets);
    }
    
    // Get pets by species
    @GetMapping("/species/{species}")
    public ResponseEntity<List<Pet>> getPetsBySpecies(@PathVariable String species) {
        List<Pet> pets = petService.getPetsBySpecies(species);
        return ResponseEntity.ok(pets);
    }
    
    // Search pets by name
    @GetMapping("/search/name")
    public ResponseEntity<List<Pet>> searchPetsByName(@RequestParam String name) {
        List<Pet> pets = petService.searchPetsByName(name);
        return ResponseEntity.ok(pets);
    }
    
    // Search pets by breed
    @GetMapping("/search/breed")
    public ResponseEntity<List<Pet>> searchPetsByBreed(@RequestParam String breed) {
        List<Pet> pets = petService.searchPetsByBreed(breed);
        return ResponseEntity.ok(pets);
    }
    
    // Get pets by age range
    @GetMapping("/age-range")
    public ResponseEntity<List<Pet>> getPetsByAgeRange(
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge) {
        List<Pet> pets = petService.getPetsByAgeRange(minAge, maxAge);
        return ResponseEntity.ok(pets);
    }
    
    // Advanced search with multiple criteria
    @GetMapping("/search")
    public ResponseEntity<List<Pet>> searchPets(
            @RequestParam(required = false) String species,
            @RequestParam(required = false) Pet.AdoptionStatus status,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) String searchTerm) {
        
        List<Pet> pets = petService.searchPets(species, status, minAge, maxAge, searchTerm);
        return ResponseEntity.ok(pets);
    }
    
    // Update pet adoption status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Pet> updatePetStatus(@PathVariable Long id, @RequestBody Pet.AdoptionStatus status) {
        try {
            Pet updatedPet = petService.updatePetStatus(id, status);
            return ResponseEntity.ok(updatedPet);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}