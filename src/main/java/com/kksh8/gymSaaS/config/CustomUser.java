package com.kksh8.gymSaaS.config;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class CustomUser extends User {
    private final String tenantSchema;

    public CustomUser(String username, String password, Collection<? extends GrantedAuthority> authorities, String tenantSchema) {
        super(username, password, authorities);
        this.tenantSchema = tenantSchema;
    }

    public String getTenantSchema() {
        return tenantSchema;
    }
}