package com.anu.cpcompendiumapi.repository;

import com.anu.cpcompendiumapi.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    // Spring Data JPA automatically creates methods like findAll(), findById(), save(), deleteById(), etc.
}
