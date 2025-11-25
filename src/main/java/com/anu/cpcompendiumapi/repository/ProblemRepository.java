package com.anu.cpcompendiumapi.repository;
import com.anu.cpcompendiumapi.entity.Problem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    List<Problem> findByUserId(Long userId);
}
