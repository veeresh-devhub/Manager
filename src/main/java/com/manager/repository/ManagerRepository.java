package com.manager.repository;

import com.manager.entity.Manager;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ManagerRepository extends JpaRepository<Manager, Long>
{

    Optional<Manager> findByName(String name);
}
