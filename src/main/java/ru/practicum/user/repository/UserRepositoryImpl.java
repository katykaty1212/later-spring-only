package ru.practicum.user.repository;

import org.springframework.stereotype.Repository;
import ru.practicum.user.model.User;

import java.util.*;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final Map<Long, User> users = new HashMap<>();
    private long count = 1;

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public Optional<User> findById(Long userId) {
        return Optional.ofNullable(users.get(userId));
    }

    @Override
    public User save(User user) {  // создать + обновить
        if (user.getId() == null) {
            user.setId(count++);
        }

        users.put(user.getId(), user);

        return user;
    }

    @Override
    public void deleteUser(Long userId) {
        users.remove(userId);
    }
}