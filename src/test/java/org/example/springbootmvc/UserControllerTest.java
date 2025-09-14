package org.example.springbootmvc;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.catalina.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest()
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void shouldSuccessCreateUser() throws Exception {
        var user = new UserDto(
                null,
                "Сережа",
                "123@mail.ru",
                29,
                null);

        String userJson = objectMapper.writeValueAsString(user);
        String createdUserJson = mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andExpect(status().is(201))
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserDto userResponse = objectMapper
                .readValue(createdUserJson, UserDto.class);

        Assertions.assertNotNull(userResponse.getId());
        Assertions.assertEquals(user.getName(), userResponse.getName());
    }

    @Test
    void shouldSuccessSearchUserId() throws Exception {
        var user = new UserDto(
                null,
                "Сережа",
                "123@mail.ru",
                29,
                null
        );
        String userJson = objectMapper.writeValueAsString(user);


        String createdUserJson = mockMvc.perform(post("/users") // сохранили в строку, созданный объект в формате JSON
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))// положили JSON в создании
                .andExpect(status().isCreated()) // 201 CREATED
                .andReturn()
                .getResponse()
                .getContentAsString();


        UserDto createdUser = objectMapper.readValue(createdUserJson, UserDto.class);// переводит из JSON  в Java


        String foundUserJson = mockMvc.perform(get("/users/{id}", createdUser.getId()))// далее сохраняем в строку наш поиск
                .andExpect(status().isOk()) // 200 OK
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserDto foundUser = objectMapper.readValue(foundUserJson, UserDto.class);// переводим в Java

        Assertions.assertEquals(createdUser.getId(), foundUser.getId()); // сравниваем Java объекты создания и поиска

        org.assertj.core.api.Assertions // здесь не помню с чем сравниваем
                .assertThat(createdUser)
                .usingRecursiveComparison()
                .isEqualTo(foundUser);
    }
}
