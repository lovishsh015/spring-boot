package com.venom.http_request_demo.repository;

import com.venom.http_request_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByNameContainingIgnoreCase(String name);

    List<User> findByAgeBetween(int min, int max);

    long countByNameContainingIgnoreCase(String name);

}
