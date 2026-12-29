package com.routepulse.busservice.repository;
import com.routepulse.busservice.model.Operator;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OperatorRepository extends JpaRepository<Operator, Long> {
    boolean existsByName(String name);
}
