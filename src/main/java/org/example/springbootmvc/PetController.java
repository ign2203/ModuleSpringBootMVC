package org.example.springbootmvc;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PetController {
    private final Logger log = LoggerFactory.getLogger(PetController.class);
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/pets")
    public List<PetDto> getAllPets(
            @RequestParam(value = "namePet", required = false) String name) {
        log.info("REST request to get all users");
        return petService.getAllPets(name);
    }


    @GetMapping("/users/{id}/pets")
    public List<PetDto> getUserPets(@PathVariable("id") Long id) {
        log.info("REST request to get all pets of a user {}", id);
        return petService.getUserPets(id);
    }


    @PostMapping("/users/{id}/pets")
    public ResponseEntity<PetDto> createPet(
            @PathVariable("id") Long id,
            @RequestBody @Valid PetDto petCreate) {

        log.info("REST request to create a pet {} for a user {}", petCreate, id);
        var createdPet = petService.createPet(id, petCreate);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("springbootmvc", "Module")
                .body(createdPet);
    }

    @GetMapping("/pets/{id}")
    public PetDto findPetById(
            @PathVariable("id") Long id) {
        log.info("REST request to find a pet with id {}", id);
        return petService.findPetById(id);
    }

    @DeleteMapping("/pets/{id}")
    public ResponseEntity<Void> deletePetById(@PathVariable("id") Long id) {
        log.info("REST request to delete pet : {}", id);
        petService.deletePetById(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .header("springbootmvc", "Module")
                .build();
    }

    @PutMapping("/pets/{id}")
    public PetDto updatePet(
            @PathVariable("id") @Valid Long id,
            @RequestBody @Valid PetDto petUpdate) {
        log.info("REST request to update user : {}", id);
        return petService.updatePet(id, petUpdate);
    }
}




