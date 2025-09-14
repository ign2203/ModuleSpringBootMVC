package org.example.springbootmvc;


import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDto> getAllUsers(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "maxAge", required = false) Integer maxAge) {
        log.info("REST request to get all users");
        return userService.getUsers(name, maxAge);
    }

    @PostMapping("/users")
    public ResponseEntity<UserDto> createUser(@RequestBody @Valid UserDto userCreate) {
        log.info("REST request to save user : {}", userCreate);
        var createdUser = userService.createUser(userCreate);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("springbootmvc", "Module")
                .body(createdUser);
    }

    @GetMapping("/users/{id}")
    public UserDto findUserById(@PathVariable("id") Long id) {
        log.info("REST request to get user : {}", id);
        return userService.findUserById(id);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable("id") Long id) {
        log.info("REST request to delete user : {}", id);
        userService.deleteUserById(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .header("springbootmvc", "Module")
                .build();
    }

    @PutMapping("/users/{id}")
    public UserDto updateUser(@PathVariable("id") @Valid Long id, @RequestBody @Valid UserDto userUpdate) {
        log.info("REST request to update user : {}", id);
        return userService.updateUser(id, userUpdate);
    }
}
