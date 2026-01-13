package com.obagaji.jwt.security.service;

import com.obagaji.jwt.security.JwtException.NoUserFound;
import com.obagaji.jwt.security.jwtSecurity.JwtGeneration;
import com.obagaji.jwt.security.models.User;
import com.obagaji.jwt.security.models.UserLogin;
import com.obagaji.jwt.security.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service

@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtGeneration jwtGeneration;
    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

    public User findUserByUsername(String username)
    {
        return userRepository.findById(username).orElseThrow(NoUserFound::new);
    }
    public String loginToToken(UserLogin userLogin)
    {
       var auth= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                userLogin.username(),userLogin.password()
        ));
        LOG.info("isAuthenticated  :" + userLogin.password());
        LOG.info("isAuthenticated  :" + userLogin.username());
        if (auth.isAuthenticated())
        {
            LOG.info("isAuthenticated  :" + auth.isAuthenticated());

            return jwtGeneration.generateToken(userLogin.username());
        }
        else return new NoUserFound().toString();
    }

}
