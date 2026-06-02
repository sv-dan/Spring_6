package org.example.controller;


import io.swagger.v3.oas.annotations.Operation;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.example.model.User;
import org.example.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Получить всех пользователей",
            description = "Возвращает список всех пользователей и отображает страницу users")
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.listUsers());
        return "users";
    }

    @GetMapping("/new")
    @Operation(summary = "Форма создания пользователя",
            description = "Отображает форму для создания нового пользователя")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        return "add-user";
    }

    @PostMapping
    @Operation(summary = "Сохранить пользователя",
            description = "Сохраняет нового пользователя в базу данных")
    public String saveUser(@ModelAttribute("user") User user) {
        userService.updateUser(user);
        return "redirect:/users";
    }

    @GetMapping("/edit")
    @Operation(summary = "Форма редактирования пользователя",
            description = "Отображает форму для редактирования существующего пользователя")
    public String editUserForm(@RequestParam("id") Long id, Model model) {
        model.addAttribute("user", userService.getUser(id));
        return "add-user";
    }

    @PostMapping("/update")
    @Operation(summary = "Обновить пользователя",
            description = "Обновляет данные существующего пользователя")
    public String updateUser(@ModelAttribute("user") User user) {
        userService.updateUser(user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    @Operation(summary = "Удалить пользователя",
            description = "Удаляет пользователя из базы данных по ID")
    public String deleteUser(@ModelAttribute("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}