package ru.practicum.user;

public class UserMapper {

    public static UserDto mapToDto(User user) {
        UserDto userDto = new UserDto();

        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());

        return userDto;
    }

    public static User mapToUser(UserDto dto) {
        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return user;
    }

    public static void updateUserFromDto(User oldUser, UserDto dto) {
        if (dto.getName() != null) {
            oldUser.setName(dto.getName());
        }

        if (dto.getEmail() != null) {
            oldUser.setEmail(dto.getEmail());
        }
    }
}