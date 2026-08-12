package ru.nail.springboot.project231tospringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import ru.nail.springboot.project231tospringboot.models.Role;
import ru.nail.springboot.project231tospringboot.models.User;
import ru.nail.springboot.project231tospringboot.service.RoleService;
import ru.nail.springboot.project231tospringboot.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String getAll(ModelMap modelMap) {
        modelMap.addAttribute("users", userService.getAll());
        return "admin/users";
    }

    @GetMapping("/new")
    public String addUser(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", roleService.getAll());
        return "admin/user-info";
    }

    @GetMapping("/edit")
    public String updateUser(
            @RequestParam("id") Long id,
            Model model) {model.addAttribute("user", userService.getId(id));
        model.addAttribute("allRoles", roleService.getAll());
        return "admin/user-info";
    }

    @PostMapping("/save")
    public String saveUser(
            @ModelAttribute("user") User user,
            @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        user.setRoles(getRolesByIds(roleIds));
        if (user.getId() == null) {
            userService.saveUser(user);
        } else {
            userService.updateUser(user);}
        return "redirect:/admin";
    }

    @PostMapping("/delete")
    public String deleteUser(
            @RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/admin";
    }

    private Set<Role> getRolesByIds(List<Long> roleIds) {
        Set<Role> roles = new HashSet<>();
        if (roleIds == null) {
            return roles;
        }
        for (Long roleId : roleIds) {
            Role role = roleService.getById(roleId);
            if (role != null) {
                roles.add(role);
            }
        }
        return roles;
    }
}
