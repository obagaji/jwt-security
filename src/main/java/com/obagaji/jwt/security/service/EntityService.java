package com.obagaji.jwt.security.service;

import com.obagaji.jwt.security.JwtException.NoUserFound;
import com.obagaji.jwt.security.models.Child;
import com.obagaji.jwt.security.models.ParentRecord;
import com.obagaji.jwt.security.models.Parents;
import com.obagaji.jwt.security.models.User;
import com.obagaji.jwt.security.repo.ChildRepository;
import com.obagaji.jwt.security.repo.ParentsRepository;
import com.obagaji.jwt.security.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EntityService {

    private final ParentsRepository parentsRepository;
    private final ChildRepository childRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public Parents addParents(ParentRecord parents)
    {

        Parents parents1 = Parents.builder()
                .parentName(parents.parentName())
                .parentChild(parents.parentChild())
                .parentAddress(parents.parentAddress())
                .userTable(parents.userTable())
                .parentUsername(parents.parentUsername())
                .build();
        Set<Child> child = parents.parentChild();
        User user = parents.userTable();
        user.setPassword(passwordEncoder.encode(parents.userTable().getPassword()));
        userRepository.save(user);
        childRepository.saveAll(child);
        return parentsRepository.save(parents1);
    }

    public List<Parents> getAllParents() {
        return parentsRepository.findAll();
    }

    public Parents getParentByUsername(String username) {
        return parentsRepository.findById(username).orElseThrow(NoUserFound::new);
    }
}
