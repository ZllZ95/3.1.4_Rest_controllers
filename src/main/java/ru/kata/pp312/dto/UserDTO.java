package ru.kata.pp312.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Set;

@Data
public class UserDTO {

    private Integer id;

    @NotEmpty(message = "Имя не должно быть пустым")
    @Size(min = 2, max = 20, message = "Длина имени должна быть от 2 до 20 символов")
    private String username;

    @NotNull(message = "Возраст не должно быть пустым")
    @Min(value = 0, message = "Возраст должен быть больше 0")
    @Max(value = 110, message = "Возраст не должен быть больше 110")
    private Integer age;

    @NotEmpty(message = "Email не должен быть пустым")
    @Email(message = "Должен быть Email")
    private String email;

    private String password;

    private Set<String> roles;
}
