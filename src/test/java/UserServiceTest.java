import org.example.config.DataConfig;
import org.example.model.User;
import org.example.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;


@WebAppConfiguration
@SpringJUnitConfig(classes = DataConfig.class)
@Transactional
public class UserServiceTest {

    private static final Logger log = LoggerFactory.getLogger(UserServiceTest.class);

    @Autowired
    private UserService userService;

    private User testUser;

    @BeforeEach
    public void setUp() {
        testUser = new User();
        testUser.setFirst_name("Gena");
        testUser.setLast_name("Pupkin");
        testUser.setEmail("GenPup@gmail.com");
    }

    @Test
    @DisplayName("Сохранение пользователя и получение его по ID")
    public void testSaveAndGetUser() {
        log.info("Тест: Запуск проверки сохранения пользователя");
        userService.updateUser(testUser);
        List<User> allUsers = userService.listUsers();
        Long userId = null;
        for (User u : allUsers) {
            if (u.getEmail().equals(testUser.getEmail())) {
                userId = u.getId();
                break;
            }
        }

        assertNotNull(userId, "ID пользователя не должен быть null после сохранения");
        User foundUser = userService.getUser(userId);
        assertNotNull(foundUser);
        assertEquals("Gena", foundUser.getFirst_name());
        assertEquals("Pupkin", foundUser.getLast_name());
        assertEquals("GenPup@gmail.com", foundUser.getEmail());
        log.info("Тест: Пользователь успешно сохранен и перепроверен в БД");
    }

    @Test
    @DisplayName("Получение списка всех пользователей")
    public void getAllUsers() {
        log.info("Тест: Запуск проверки вывода всех пользователей");
        userService.updateUser(testUser);
        List<User> users = userService.listUsers();
        assertNotNull(users);
        assertFalse(users.isEmpty(), "Список пользователей не должен быть пустым");

        log.info("Тест: Все пользователи успешно вывелись");
    }

    @Test
    @DisplayName("Обновление данных существующего пользователя")
    public void testUpdateUser() {
        log.info("Тест: Запуск проверки обновления пользователя");
        userService.updateUser(testUser);
        List<User> allUsers = userService.listUsers();
        Long userId = null;
        for (User u : allUsers) {
            if (u.getEmail().equals(testUser.getEmail())) {
                userId = u.getId();
                break;
            }
        }

        assertNotNull(userId, "ID должен быть присвоен после сохранения");
        User userToUpdate = userService.getUser(userId);
        assertNotNull(userToUpdate, "Пользователь должен существовать");
        userToUpdate.setFirst_name("Влад");
        userService.updateUser(userToUpdate);
        User updatedUser = userService.getUser(userId);
        assertNotNull(updatedUser);
        assertEquals("Влад", updatedUser.getFirst_name());
        log.info("Тест: Обновление успешно подтверждено");
    }

    @Test
    @DisplayName("Удаление пользователя из базы данных")
    public void testDeleteUser() {
        log.info("Тест: Запуск проверки удаления пользователя");
        userService.updateUser(testUser);
        List<User> allUsers = userService.listUsers();
        Long userId = null;
        for (User u : allUsers) {
            if (u.getEmail().equals(testUser.getEmail())) {
                userId = u.getId();
                break;
            }
        }

        assertNotNull(userId, "ID должен быть присвоен перед удалением");
        userService.deleteUser(userId);
        User deletedUser = userService.getUser(userId);
        assertNull(deletedUser, "Пользователь должен быть null после удаления");
        log.info("Тест: Удаление успешно подтверждено");
    }
}