package ru.practicum.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.exception.NotFoundException;
import ru.practicum.user.mapper.UserMapperMapstruct;
import ru.practicum.user.model.UserDto;
import ru.practicum.user.model.User;
import ru.practicum.user.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository repository;
    private final UserMapperMapstruct userMapperMapstruct;

    @Override
    public List<UserDto> getAllUsers() {
        return repository.findAll().stream()
                .map(userMapperMapstruct::mapToDto)
                .toList();
    }

    @Override
    public UserDto getUserById(Long userId) {
        return repository.findById(userId)
                .map(userMapperMapstruct::mapToDto)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
    }

    @Override
    public User findUserEntityById(Long userId) {
        return repository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
    }

    @Override
    public UserDto createUser(UserDto dto) {
        User user = userMapperMapstruct.mapToUser(dto);
        User saved = saveUser(user);
        return userMapperMapstruct.mapToDto(saved);
    }

    @Override
    public UserDto updateUser(Long userId, UserDto dto) {
        User oldUser = repository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
        userMapperMapstruct.updateUserFromDto(dto, oldUser);
        User saved = saveUser(oldUser);
        return userMapperMapstruct.mapToDto(saved);
    }

    private User saveUser(User user) {
        return repository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        repository.deleteById(userId);
    }
}