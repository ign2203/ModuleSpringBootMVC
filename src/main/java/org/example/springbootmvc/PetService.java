package org.example.springbootmvc;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PetService {
    private Long idCounterPet = 0L;
    private final Map<Long, PetDto> petMap;
    private final UserService userService;

    public PetService(UserService userService) {
        this.idCounterPet = 0L;
        this.petMap = new HashMap<>();
        this.userService = userService;
    }


    public List<PetDto> getAllPets(String name) {
        return petMap.values()
                .stream()
                .filter(pet -> name == null || pet.getName().equals(name))
                .toList();
    }

    public List<PetDto> getUserPets(Long id) {
        var searchUser = userService.findUserById(id);
        return searchUser.getPets();
    }


    public PetDto createPet(Long id, PetDto petCreate) {
        var searchUser = userService.findUserById(id);
        List<PetDto> UserPets = searchUser.getPets();
        var newId = ++idCounterPet;
        var newPetDTO = new PetDto(
                newId,
                petCreate.getName(),
                id);
        petMap.put(newId, newPetDTO);
        UserPets.add(newPetDTO);
        return newPetDTO;
    }

    public PetDto findPetById(Long id) {
        return Optional.ofNullable(petMap.get(id))
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + id + " not found"));
    }


    public void deletePetById(Long id) {
        var result = petMap.remove(id);
        if (result == null) {
            throw new NoSuchElementException("Pet with id " + id + " not found");
        }
        UserDto owner = userService.findUserById(result.getUserId());
        owner.getPets().removeIf(p -> p.getId().equals(id));
    }

    public PetDto updatePet(@Valid Long id, @Valid PetDto petUpdate) {

        var existingPet = petMap.get(id);
        if (existingPet == null) {
            throw new NoSuchElementException("Pet with id " + id + " not found");
        }

        if (!existingPet.getUserId().equals(petUpdate.getUserId())) {
            var oldUser = userService.findUserById(existingPet.getUserId());
            if (oldUser != null) {
                oldUser.getPets().removeIf(p -> p.getId().equals(id));
            }
        }

        var newUser = userService.findUserById(petUpdate.getUserId());
        if (newUser == null) {
            throw new NoSuchElementException("User with id " + petUpdate.getUserId() + " not found");
        }
        var updatedPet = new PetDto(
                id,
                petUpdate.getName(),
                petUpdate.getUserId()
        );
        petMap.put(id, updatedPet);
        newUser.getPets().add(updatedPet);
        return updatedPet;
    }
}




