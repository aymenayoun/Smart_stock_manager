package com.triplea.InventoryManagementSystem.repository;

import com.triplea.InventoryManagementSystem.entity.User;

import java.util.Optional;

//import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    //User findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsernameOrEmail(String username, String email);
    //List<User> findByIdIn(List<Long> userIds);
    //Boolean existsByUsername(String username);
    //Boolean existsByEmail(String email);

}
