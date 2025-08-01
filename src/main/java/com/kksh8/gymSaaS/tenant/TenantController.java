//package com.kksh8.gymSaaS.tenant;
//
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/tenants")
//public class TenantController {
//
//    private final TenantService tenantService;
//
//    public TenantController(TenantService tenantService) {
//        this.tenantService = tenantService;
//    }
//
//    @PostMapping
//    public ResponseEntity<String> createTenant(@RequestParam String name, @RequestParam String plan) {
//        tenantService.registerNewTenant(name, plan);
//        return ResponseEntity.ok("Tenant created successfully");
//    }
//}
