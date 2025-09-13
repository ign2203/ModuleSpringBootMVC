package org.example.springbootmvc;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;


/*
ТЗ -
1. Валидация: Используйте аннотации из javax.validation для валидации полей в классах User и Pet .
Например, @NotNull , @Email для поля email в классе User
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
// я не помню для чего данная аннотация, но вроде бы нужно для того
//чтобы PetDto имел все поля для заполнения

public class PetDTO {

    @Null // поставил потому что id будет проставлять сервис
    private Long id;

    @NotNull
    @Min(1)
    @Size(min = 1, max = 20)
    private String name;


    @NotNull
    private Long userId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public PetDTO(Long id, String name, Long userId) {
        this.id = id;
        this.name = name;
        this.userId = userId;
    }
}




