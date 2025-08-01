package com.kksh8.gymSaaS.controller;

import com.kksh8.gymSaaS.tenant.TenantService;
import com.kksh8.gymSaaS.dto.SignupForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final TenantService tenantService;

    public AuthController(TenantService tenantService) {
        this.tenantService = tenantService;
    }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("form", new SignupForm());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute("form") SignupForm form, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "signup";
        }
        tenantService.signUp(form.getGymName(), form.getEmail(), form.getPassword(), form.getPlan());
        return "redirect:/login?registered";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}