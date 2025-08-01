package com.kksh8.gymSaaS.service;

import com.kksh8.gymSaaS.config.CustomUser;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublicUserDetailsService implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    public PublicUserDetailsService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String sql = """
            SELECT mu.email, mu.password, mu.role, t.schema_name
            FROM master_user mu
            JOIN tenant t ON t.id = mu.tenant_id
            WHERE mu.email = ?
        """;

        return jdbcTemplate.query(sql, rs -> {
            if (!rs.next()) throw new UsernameNotFoundException("User not found");
            String email = rs.getString("email");
            String password = rs.getString("password");
            String role = rs.getString("role");
            String schema = rs.getString("schema_name");
            List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
            return new CustomUser(email, password, authorities, schema);
        }, username);
    }
}