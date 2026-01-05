package com.obagaji.jwt.security.models;


import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Setter
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Parents {


    @Id
    private String parentUsername;
    private String parentName;
    @Embedded
    private Address parentAddress;
    @OneToMany(mappedBy = "childParent")
    private Set<Child> parentChild;
    @OneToOne
    private User userTable;
}
