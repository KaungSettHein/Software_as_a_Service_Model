package com.kksh8.gymSaaS.controller;

import com.kksh8.gymSaaS.entity.GymMember;
import com.kksh8.gymSaaS.repository.GymMemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/users")
public class UserController {

    private final GymMemberRepository gymMemberRepository;

    public UserController(GymMemberRepository gymMemberRepository) {
        this.gymMemberRepository = gymMemberRepository;
    }

    @GetMapping
    public String listUsers(Model model) {
        List<GymMember> users = gymMemberRepository.findAll();
        model.addAttribute("users", users);
        return "tenant/user_list";
    }

    @GetMapping("/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new GymMember());
        return "tenant/user_form";
    }

    @PostMapping
    public String saveUser(@ModelAttribute GymMember user) {
        user.setId(UUID.randomUUID());
        gymMemberRepository.save(user);
        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable UUID id, Model model) {
        GymMember user = gymMemberRepository.findById(id).orElseThrow();
        model.addAttribute("user", user);
        return "tenant/user_edit";
    }

    @PostMapping("/update")
    public String updateUser(@ModelAttribute GymMember user) {
        gymMemberRepository.save(user);
        return "redirect:/users";
    }
}
