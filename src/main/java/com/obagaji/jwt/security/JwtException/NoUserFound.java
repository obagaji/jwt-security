package com.obagaji.jwt.security.JwtException;

import com.obagaji.jwt.security.models.User;

import java.util.function.Supplier;

public class NoUserFound extends RuntimeException implements Supplier<User> {
    @Override
    public User get() {
        return User.builder()
                .username(" No Username Found")
                .roles(" No Role assigned")
                .password(" No Password Found")
                .build();
    }
}
