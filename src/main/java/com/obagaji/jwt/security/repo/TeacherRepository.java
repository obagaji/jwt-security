package com.obagaji.jwt.security.repo;

import com.obagaji.jwt.security.models.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher,String> {
}
