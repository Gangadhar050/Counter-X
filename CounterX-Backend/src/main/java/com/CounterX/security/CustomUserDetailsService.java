
package com.CounterX.security;

import com.CounterX.entity.Admin;
import com.CounterX.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    @Autowired
    private AdminRepository repository;

    @Override
    public UserDetails loadUserByUsername(
            String email)
            throws UsernameNotFoundException {

        Admin admin = repository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Admin Not Found"));

        return new User(
                admin.getEmail(),
                admin.getPassword(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                "ROLE_ADMIN"))
        );
    }
}
