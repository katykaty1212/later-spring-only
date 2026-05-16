//package userTest;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mapstruct.factory.Mappers;
//import ru.practicum.user.mapper.UserMapperMapstruct;
//import ru.practicum.user.model.User;
//import ru.practicum.user.model.UserDto;
//import ru.practicum.user.repository.UserRepositoryImpl;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//
//public class UserRepositoryImplTest {
//    UserRepositoryImpl userRepository = new UserRepositoryImpl();
//    UserMapperMapstruct userMapperMapstruct;
//    User user;
//    User user1;
//
//    @BeforeEach
//    void setUp() {
//        userMapperMapstruct = Mappers.getMapper(UserMapperMapstruct.class);
//
//        user = new User();
//        user.setName("Вася");
//        user.setEmail("vasya@ya.ru");
//        userRepository.save(user);
//
//        user1 = new User();
//        user1.setName("Петя");
//        user1.setEmail("petya@ya.ru");
//        userRepository.save(user1);
//    }
//
//    @Test
//    void createUserAndIdTest() {
//        assertEquals(2, userRepository.findAll().size());
//
//        Optional<User> foundUser = userRepository.findById(user.getId());
//        assertTrue(foundUser.isPresent());
//
//        User savedUser = foundUser.get();
//        assertEquals(1L, savedUser.getId());
//        assertEquals("Вася", savedUser.getName());
//        assertEquals("vasya@ya.ru", savedUser.getEmail());
//    }
//
//    @Test
//    void updateUserAndIdTest() {
//        UserDto dto = new UserDto();
//        dto.setName("Вован");
//        dto.setEmail("vovan@ya.ru");
//
//        User existingUser = userRepository.findById(user.getId()).get();
//        userMapperMapstruct.updateUserFromDto(dto, existingUser);
//        userRepository.save(existingUser);
//
//        assertEquals(2, userRepository.findAll().size());
//
//        Optional<User> foundUser = userRepository.findById(user.getId());
//        User savedUser = foundUser.get();
//        assertEquals(1L, savedUser.getId());
//        assertEquals("Вован", savedUser.getName());
//        assertEquals("vovan@ya.ru", savedUser.getEmail());
//    }
//
//    @Test
//    void findUserByIdTest() {
//        Optional<User> foundUser = userRepository.findById(2L);
//        assertTrue(foundUser.isPresent());
//        assertEquals(user1, foundUser.get());
//
//        Optional<User> throwUser = userRepository.findById(999L);
//        assertTrue(throwUser.isEmpty());
//    }
//
//    @Test
//    void findAllUserTest() {
//        assertNotNull(userRepository.findAll());
//        assertEquals(2, userRepository.findAll().size());
//    }
//}