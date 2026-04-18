package ru.practicum.user.mapper;

import org.mapstruct.*;
import ru.practicum.user.model.User;
import ru.practicum.user.model.UserDto;

@Mapper(componentModel = "spring")
public interface UserMapperMapstruct {
    UserDto mapToDto(User user);

    User mapToUser(UserDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UserDto dto, @MappingTarget User user);
}
