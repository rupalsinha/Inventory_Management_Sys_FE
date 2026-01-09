package com.sboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sboot.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Count categories
    Long countBy();
}