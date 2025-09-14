package org.example.springbootmvc;


import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    private Long idCounterUser = 0L;
    private final Map<Long, UserDto> userMap;

    public UserService() {
        this.idCounterUser = 0L;
        this.userMap = new HashMap<>();
    }

    public List<UserDto> getUsers(String name, Integer maxAge) {
        return userMap.values()
                .stream()
                .filter(user -> name == null || user.getName().equals(name))
                .filter(user -> maxAge == null || user.getAge() < maxAge)
                .toList();
    }

    public UserDto createUser(UserDto userCreate) {
        var newId = ++idCounterUser;
        var newUser = new UserDto(
                newId,
                userCreate.getName(),
                userCreate.getEmail(),
                userCreate.getAge(),
                userCreate.getPets()
        );
        userMap.put(newId, newUser);
        return newUser;
    }

    public UserDto findUserById(Long id) {
        return Optional.ofNullable(userMap.get(id))
                .orElseThrow(() -> new NoSuchElementException("User with id " + id + " not found"));
    }

    public void deleteUserById(Long id) {
        var result = userMap.remove(id);
        if (result == null) {
            throw new NoSuchElementException("User with id " + id + " not found");
        }
    }

    public UserDto updateUser(Long id, UserDto userUpdate) {
        if (userMap.get(id) == null) {
            throw new NoSuchElementException("User with id " + id + " not found");
        }
        var newUser = new UserDto(
                id,
                userUpdate.getName(),
                userUpdate.getEmail(),
                userUpdate.getAge(),
                userUpdate.getPets()
        );
        userMap.put(id, newUser);
        return newUser;
    }
}
