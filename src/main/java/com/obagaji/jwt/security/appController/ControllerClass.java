package com.obagaji.jwt.security.appController;

import com.obagaji.jwt.security.JwtException.NoUserFound;
import com.obagaji.jwt.security.jwtSecurity.JwtGeneration;
import com.obagaji.jwt.security.models.ParentRecord;
import com.obagaji.jwt.security.models.Parents;
import com.obagaji.jwt.security.models.User;
import com.obagaji.jwt.security.models.UserLogin;
import com.obagaji.jwt.security.service.EntityService;
import com.obagaji.jwt.security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ControllerClass {

    private final EntityService entityService;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtGeneration jwtGeneration;

    @GetMapping("/parents")
    public ResponseEntity<List<Parents>>getAllParents()
    {
        return ResponseEntity.ok(entityService.getAllParents());
    }
    @GetMapping("/access")
    public ResponseEntity<String>getAccessInfo()
    {
        return ResponseEntity.ok("Access given: Thanks");
    }
    @PostMapping("/login")
    public ResponseEntity<String>loginToGetToken(@RequestBody UserLogin userLong)
    {
        return ResponseEntity.ok(userService.loginToToken( userLong));

    }
    @PostMapping("/register/parent")
    public ResponseEntity<String>addToParentTable(@RequestBody ParentRecord parentRecord )
    {
       Parents parents= entityService.addParents(parentRecord);
       if (parents !=null)
       {
           return ResponseEntity.ok(jwtGeneration.generateToken(parents.getParentUsername()));
       }
       else return ResponseEntity.status(400).body(new NoUserFound().toString());
    }

    @GetMapping("/parent/{username}")
    public ResponseEntity<Parents>getParent(@PathVariable("username")String username)
    {
        return ResponseEntity.ok(entityService.getParentByUsername(username));
    }

}
