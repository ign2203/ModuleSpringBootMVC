package org.example.springbootmvc;


import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // не совсем помню, для чего данная аннотация, но насколько я помню,
// это мостик соединения наших запросов пот клиента в нашу программу
public class UserController {

    private final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/users")
    public List<UserDTO> getAllUsers() {
        log.info("REST request to get all users");
        return userService.getAllUsers();
    }

    @PostMapping("/users")
/*
Здесь буду писать свой разбор данного метода
PostMapping - это аннотация, для случаев, если мы создаем какой либо объект или добавляем
ResponseEntity - это определенный тип, но только вот не совсем помню какой и для чего он
по логике мы должны вернуть после создания самого пользователя
RequestBody - это нужно чтобы мы указали что при использовании данного метода будет тело запроса с полями UserDTO
@Valid - аннотация валидности нашего тело
чтобы все поля, соответствовали валидности классу UserDTO, т.е. они должны соответствования требованиям нашим указынным аннотациям в UserDto
 */


    public ResponseEntity<UserDTO> createUser(@RequestBody @Valid UserDTO userCreate) {
        log.info("REST request to save user : {}", userCreate); // Логируем
        var createdUser = userService.createUser(userCreate); // создаем пользователя через сервис,
        /*
        Только у меня ход мыслей, а в данном классе, данный метод что возвращает Json формат или Java объект
        может быть ResponseEntity нужен для того чтобы вернуть Json формат?
        или он нужен для того чтобы, указать статус создания  201 ?
         */
        return ResponseEntity
                .status(HttpStatus.CREATED) // возвращаем статус 201
                .header("springbootmvc", "Module") // указываем заголов header
                .body(createdUser); // возвращаем само тело, я так понимаю если мы возвращаем тело, то возвращает он Json формат, только нужно вспомнить что такое ResponseEntity
    }


}
