package com.kksh8.gymSaaS.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final JdbcTemplate jdbcTemplate;

    public AdminController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/tenants")
    public String viewTenants(Model model) {
        List<Map<String, Object>> tenants = jdbcTemplate.queryForList("SELECT * FROM public.tenant");
        model.addAttribute("tenants", tenants);
        return "admin/tenant_list";
    }
}