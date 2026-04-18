package ru.practicum.user.repository;

import ru.practicum.user.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findAll();

    Optional<User> findById(Long userId);

    User save(User user);

    void deleteUser(Long userId);
}