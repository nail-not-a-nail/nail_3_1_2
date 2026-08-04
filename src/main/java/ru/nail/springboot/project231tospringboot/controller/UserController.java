package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.service.UserService;


@Controller
@RequestMapping("")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping(value="")
    public String getAll (ModelMap modelMap) {
        modelMap.addAttribute("users", userService.getAll());
        return "user/users";
    }

    @GetMapping("/addUser")
    public String addUser (Model model) {
        User user = new User();
        model.addAttribute("user", user);
        return "user/user-info";
    }

    @PostMapping("/saveAddUser")
    public String saveAddUser (@ModelAttribute("user") User user) {
        userService.saveUser(user);
        return "redirect:/";
    }

    @GetMapping("/deleteUser")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/";
    }

    @GetMapping("/updateUser")
    public String updateUser (@RequestParam("id") Long id, Model model) {
        User user = userService.getId(id);
        model.addAttribute("user", user);
        return "user/user-info";
    }

    @PostMapping("/saveUpdateUser")
    public String saveUpdateUser (@ModelAttribute("user") User user) {
        userService.updateUser(user);
        return "redirect:/";
    }
}

