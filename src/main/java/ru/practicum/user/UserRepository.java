package ru.practicum.user;

import java.util.List;
import java.util.Optional;

interface UserRepository {
    List<User> findAll();

    Optional<User> findById(Long userId);

    User save(User user);

    void deleteUser(Long userId);
}