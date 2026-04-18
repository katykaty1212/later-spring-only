package ru.practicum.user.service;

import ru.practicum.user.model.User;
import ru.practicum.user.model.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();

    UserDto getUserById(Long userId);

    User findUserEntityById(Long userId);

    UserDto createUser(UserDto dto);

    UserDto updateUser(Long userId, UserDto dto);

    void deleteUser(Long userId);

}