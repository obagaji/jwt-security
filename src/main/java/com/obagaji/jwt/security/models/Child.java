package com.obagaji.jwt.security.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Child {

    @Id
    private String childUsername;
  /*  @ManyToOne
    @JoinColumn(name = "child_parent_fk")
    private Parents childParent*/;
  /*  @ManyToOne
    @JoinColumn(name = "teacher_child_fk")
    private Teacher teacher;*/
    @OneToOne
    @JoinColumn(name = "user_child_fk")
    private User childUser;
}
