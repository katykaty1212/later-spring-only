package userTest;

import org.junit.jupiter.api.Test;
import ru.practicum.user.User;
import ru.practicum.user.UserDto;
import ru.practicum.user.UserMapper;

import static org.junit.jupiter.api.Assertions.*;

public class UserMapperTest {

    @Test
    void mapToDtoShouldCopyFieldsWhenUserIsValid() {
        User user = new User();
        user.setId(1L);
        user.setName("Вася");
        user.setEmail("vasya@ya.ru");

        UserDto dto = UserMapper.mapToDto(user);

        assertNotNull(dto);
        assertEquals(user.getName(), dto.getName());
        assertEquals(user.getEmail(), dto.getEmail());
    }

    @Test
    void mapToUserShouldCopyFieldsWhenUserIsValid() {
        UserDto dto = new UserDto();
        dto.setName("Вася");
        dto.setEmail("vasya@ya.ru");

        User user = UserMapper.mapToUser(dto);

        assertNotNull(dto);
        assertEquals(dto.getName(), user.getName());
        assertEquals(dto.getEmail(), user.getEmail());
        assertNull(user.getId());
    }

    @Test
    void updateUserFromDtoTest() {
        UserDto dto = new UserDto();
        dto.setName("Петя");
        dto.setEmail("petya@ya.ru");

        User user = new User();
        user.setId(1L);
        user.setName("Вася");
        user.setEmail("vasya@ya.ru");

        UserMapper.updateUserFromDto(user, dto);

        assertEquals("Петя", user.getName());
        assertEquals("petya@ya.ru", user.getEmail());
        assertEquals(1L, user.getId());
    }
}
