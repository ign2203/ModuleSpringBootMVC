package org.example.springbootmvc;


import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service //добавляем аннотацию сервис, для того чтобы Spring создал bin
public class UserService {

    private Long idCounterUser = 0L;
    private final Map<Long, UserDTO> userMap;

    public UserService() {
        this.idCounterUser = 0L;
        this.userMap = new HashMap<>();
    }

    public List<UserDTO> getAllUsers() {
        return userMap.values()
                .stream()
                .toList();
    }


    /*
    здесь ошибка у меня в этом методе, потому что я думаю, что как то не правильно использую создания самого UserDTO
    почему? потому что на лекции ментор использовал класс record,
    я же в свою очередь по ТЗ не могу это делать, тем самым я думаю здесь ошибка
     */
    public UserDTO createUser(UserDTO userCreate) {
        var newId = ++idCounterUser;
        var newUser = new UserDTO(
                newId,
                userCreate.getName(),
                userCreate.getEmail(),
                userCreate.getAge(),
                userCreate.getPets()
                );
        userMap.put(newId, newUser);
        return newUser;
    }
}
