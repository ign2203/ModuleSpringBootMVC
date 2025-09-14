package org.example.springbootmvc;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.NoSuchElementException;
import java.util.Objects;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private PetService PetService;
    @Autowired
    private UserService userService;


    private ObjectMapper objectMapper = new ObjectMapper();
    @Autowired
    private PetService petService;


    @Test
    void shouldSuccessCreatePet() throws Exception {
        var user = new UserDto(
                null,
                "Сережа",
                "123@mail.ru",
                29,
                null);
        user = userService.createUser(user);

        var pet = new PetDto(
                null,
                "Тузик",
                null
        );
        String petJson = objectMapper.writeValueAsString(pet);

        String createdPetJson = mockMvc.perform(post("/users/{id}/pets", user.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(petJson))
                .andExpect(status().is(201))// выводим статус
                .andReturn() // даем результат
                .getResponse()
                .getContentAsString();

        PetDto petResponse = objectMapper
                .readValue(createdPetJson, PetDto.class);

        Assertions.assertNotNull(petResponse.getId());
        Assertions.assertEquals(pet.getName(), petResponse.getName());
    }

    @Test
    void shouldSuccessSearchPetId() throws Exception {
        var user = new UserDto(
                null,
                "Сережа",
                "123@mail.ru",
                29,
                null);
        user = userService.createUser(user);

        var pet = new PetDto(
                null,
                "Тузик",
                null
        );
        pet = petService.createPet(user.getId(), pet);

        String foundPetJson = mockMvc.perform(get("/pets/{id}", pet.getId()))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        PetDto foundPet = objectMapper.readValue(foundPetJson, PetDto.class);

        Assertions.assertEquals(pet.getId(), foundPet.getId());

        org.assertj.core.api.Assertions
                .assertThat(pet)
                .usingRecursiveComparison()
                .isEqualTo(foundPet);
    }

    @Test
    void shouldSuccessDeletePet() throws Exception {

        var user = new UserDto(
                null,
                "Сережа",
                "123@mail.ru",
                29,
                null);
        user = userService.createUser(user);

        var pet = new PetDto(
                null,
                "Тузик",
                null
        );
        pet = petService.createPet(user.getId(), pet);
        Long petId = Objects.requireNonNull(pet.getId());

        mockMvc.perform(delete("/pets/{id}", petId))
                .andExpect(status()
                        .isNoContent());

        Assertions.assertThrows(NoSuchElementException.class,
                () -> petService.findPetById(petId));

        Assertions.assertTrue(user.getPets().stream()
                .noneMatch(p -> petId.equals(p.getId())));
    }
}
