package ru.practicum.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.exception.NotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
class UserServiceImpl implements UserService {
    private final UserRepository repository;

    @Override
    public List<UserDto> getAllUsers() {
        return repository.findAll().stream()
                .map(UserMapper::mapToDto)
                .toList();
    }

    @Override
    public UserDto getUserById(Long userId) {
        return repository.findById(userId)
                .map(UserMapper::mapToDto)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
    }

    @Override
    public User findUserEntityById(Long userId) {
        return repository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
    }

    @Override
    public UserDto createUser(UserDto dto) {
        User user = UserMapper.mapToUser(dto);
        User saved = saveUser(user);
        return UserMapper.mapToDto(saved);
    }

    @Override
    public UserDto updateUser(Long userId, UserDto dto) {
        User oldUser = repository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с ID: " + userId + " не найден."));
        UserMapper.updateUserFromDto(oldUser, dto);
        User saved = saveUser(oldUser);
        return UserMapper.mapToDto(saved);
    }

    private User saveUser(User user) {
        return repository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        repository.deleteUser(userId);
    }
}