package com.example.rpg_ia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rpg_ia.entity.User;


import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
