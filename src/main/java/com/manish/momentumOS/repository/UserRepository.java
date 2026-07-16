package com.manish.momentumOS.repository;

import com.manish.momentumOS.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    Optional<UserEntity> findByName(String name);
    boolean existsByEmail(String name);

}
