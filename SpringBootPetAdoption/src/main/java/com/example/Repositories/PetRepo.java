package com.example.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Entities.Pet;

import java.util.List;

@Repository
public interface PetRepo extends JpaRepository<Pet, Long> {
    
    // Find pets by species
    List<Pet> findBySpecies(String species);
    
    // Find pets by status
    List<Pet> findByStatus(Pet.AdoptionStatus status);
    
    // Find pets by species and status
    List<Pet> findBySpeciesAndStatus(String species, Pet.AdoptionStatus status);
    
    // Find pets by name containing (case-insensitive search)
    @Query("SELECT p FROM Pet p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Pet> findByNameContainingIgnoreCase(@Param("name") String name);
    
    // Find pets by breed containing (case-insensitive search)
    @Query("SELECT p FROM Pet p WHERE LOWER(p.breed) LIKE LOWER(CONCAT('%', :breed, '%'))")
    List<Pet> findByBreedContainingIgnoreCase(@Param("breed") String breed);
    
    // Find pets by age range
    List<Pet> findByAgeBetween(Integer minAge, Integer maxAge);
    
    // Find available pets (for adoption)
    @Query("SELECT p FROM Pet p WHERE p.status = 'AVAILABLE' ORDER BY p.createdAt DESC")
    List<Pet> findAvailablePets();
    
    // Search pets by multiple criteria
    @Query("SELECT p FROM Pet p WHERE " +
           "(:species IS NULL OR p.species = :species) AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:minAge IS NULL OR p.age >= :minAge) AND " +
           "(:maxAge IS NULL OR p.age <= :maxAge) AND " +
           "(:searchTerm IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(p.breed) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    List<Pet> findPetsByCriteria(@Param("species") String species,
                                @Param("status") Pet.AdoptionStatus status,
                                @Param("minAge") Integer minAge,
                                @Param("maxAge") Integer maxAge,
                                @Param("searchTerm") String searchTerm);
}