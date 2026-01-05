package com.obagaji.jwt.security.models;


import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Teacher {

    @Id
    private String teacherUserName;
    private String teacherName;
    @OneToMany(mappedBy = "teacher",orphanRemoval = false,fetch = FetchType.LAZY)
    private Set<Child> teacherChild;
    @OneToOne
    @JoinColumn(name = "username_fk")
    private User user;
}
