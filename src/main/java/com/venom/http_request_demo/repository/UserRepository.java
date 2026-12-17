package com.venom.http_request_demo.repository;

import com.venom.http_request_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByNameContainingIgnoreCase(String name);

    Optional<User> findByName(String name);

    List<User> findByAgeBetween(int min, int max);

    long countByNameContainingIgnoreCase(String name);

}
