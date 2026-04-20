package ru.kata.pp312.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.kata.pp312.dto.UserDTO;
import ru.kata.pp312.exception_handling.NoSuchUserException;
import ru.kata.pp312.exception_handling.UserIncorrectData;
import ru.kata.pp312.model.Role;
import ru.kata.pp312.model.User;
import ru.kata.pp312.service.RoleService;
import ru.kata.pp312.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api")
public class APIController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @GetMapping("/roles")
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    @GetMapping("/users")
    public List<User> findAll() {
        List<User> allUsers = userService.index();
        return allUsers;
    }

    @GetMapping("/users/{id}")
    public User findOne(@PathVariable String id) {
        User user = userService.show(Integer.parseInt(id));


        return user;
    }

    @PostMapping("/users")
    public User addUser(@RequestBody UserDTO userDTO) {
        User user = convertToEntity(userDTO);
        userService.save(user);
        return user;
    }

    private User convertToEntity(UserDTO userDTO) {
        User user = new User();
        user.setId(userDTO.getId());
        user.setUsername(userDTO.getUsername());
        user.setAge(userDTO.getAge());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());

        if (userDTO.getRoles() != null && !userDTO.getRoles().isEmpty()) {
            Set<Role> roles = userDTO.getRoles().stream()
                    .map(roleName -> {
                        Role role = roleService.getRoleByName(roleName);
                        if (role == null) {
                            throw new RuntimeException("Role not found: " + roleName);
                        }
                        return role;
                    })
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        } else {
            user.setRoles(new HashSet<>());
        }

        return user;
    }

    @PutMapping("/users")
    public User updateUser(@RequestBody UserDTO userDTO) {
        userService.save(convertToEntity(userDTO));
        return userService.show(userDTO.getId());
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable String id) {
     User user = userService.show(Integer.parseInt(id));
     if (user == null) {
         throw new NoSuchUserException("Пользователя с ID: " +id + " нет в базе данных");
     }

        userService.delete(Integer.parseInt(id));
        return "Пользователь с ID: "+ id + " был удален!";
    }


}

