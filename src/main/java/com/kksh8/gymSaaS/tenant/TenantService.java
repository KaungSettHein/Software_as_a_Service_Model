package com.kksh8.gymSaaS.tenant;

import org.flywaydb.core.Flyway;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TenantService {

    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;
    private final PasswordEncoder passwordEncoder;

    public TenantService(JdbcTemplate jdbcTemplate, DataSource dataSource, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
        this.passwordEncoder = passwordEncoder;
    }

    public void signUp(String gymName, String email, String rawPassword, String plan) {
        String schema = toSchemaName(gymName);
        UUID tenantId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();

        // 1) create tenant row
        jdbcTemplate.update(
                "INSERT INTO tenant(id, name, schema_name, plan, created_at) VALUES (?, ?, ?, ?, ?)",
                tenantId,
                gymName,
                schema,
                plan,
                LocalDateTime.now()
        );

        // 2) create schema
        jdbcTemplate.execute("CREATE SCHEMA IF NOT EXISTS " + schema);

        // 3) migrate schema with Flyway
        Flyway.configure()
                .dataSource(dataSource)
                .schemas(schema)
                .locations("classpath:db/migration/tenants")
                .baselineOnMigrate(true)
                .load()
                .migrate();

        // 4) create owner user in master_user (public)
        jdbcTemplate.update("""
            INSERT INTO master_user(id, email, password, role, tenant_id)
            VALUES (?, ?, ?, ?, ?)
        """, userId, email, passwordEncoder.encode(rawPassword), "TENANT", tenantId);
    }

    private String toSchemaName(String gymName) {
        return gymName.toLowerCase().replaceAll("[^a-z0-9]", "_") + "_" + UUID.randomUUID().toString().substring(0,8);
    }
}
