package com.obagaji.jwt.security.repo;

import com.obagaji.jwt.security.models.Child;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChildRepository extends JpaRepository<Child,String> {
}
