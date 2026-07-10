package com.manish.momentumOS.repository;

import com.manish.momentumOS.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {

    Optional<CategoryEntity> findByName(String name);
    Optional<CategoryEntity> findById(Long id);
    boolean                  existsByName(String name);


}
