package com.triplea.InventoryManagementSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.triplea.InventoryManagementSystem.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    //Category findByName(String name);
    Optional<Category> findByName(String name);
}
