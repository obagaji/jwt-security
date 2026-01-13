package com.obagaji.jwt.security.jwtSecurity;

import com.obagaji.jwt.security.JwtException.NoUserFound;
import com.obagaji.jwt.security.models.User;
import com.obagaji.jwt.security.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class JwtUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    private final User user;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow(NoUserFound::new);
    }
}
