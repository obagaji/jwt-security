package com.obagaji.jwt.security.models;

import org.springframework.stereotype.Component;


public record UserLogin(String username, String password) {
}
