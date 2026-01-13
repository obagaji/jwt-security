package com.obagaji.jwt.security.service;

import com.obagaji.jwt.security.models.Address;
import com.obagaji.jwt.security.models.Child;
import com.obagaji.jwt.security.models.Parents;
import com.obagaji.jwt.security.models.User;
import com.obagaji.jwt.security.repo.ChildRepository;
import com.obagaji.jwt.security.repo.ParentsRepository;
import com.obagaji.jwt.security.repo.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@ExtendWith(SpringExtension.class)
class EntityServiceTest {

    @Autowired
    ParentsRepository parentsRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    ChildRepository childRepository;
    @Autowired


    @Test
    void addParents() {
        User userChild = User.builder()
                .username("childuser")
                .password("childpass")
                .roles("user")
                .build();
        userRepository.save(userChild);
        Child child = Child.builder()
                .childUser(userChild)
                .childUsername("david")
                .build();
        childRepository.save(child);
        Set<Child> childSet = new HashSet<>();
        childSet.add(child);
        User user = User.builder()
                .username("odagboyi")
                .password("password")
                .roles("user")
                .build();
        userRepository.save(user);
        Parents parents = Parents.builder()
                .parentAddress(new Address("Nigeria","Lagos","Ojo"))
                .parentUsername("odagboyi")
                .parentName("daniel")
                .userTable(user)
                .parentChild(childSet)
                .build();
        Parents p = parentsRepository.save(parents);
   //     assertSame(p,parents);

    }
}