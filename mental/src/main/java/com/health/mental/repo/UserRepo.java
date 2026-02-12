package com.health.mental.repo;

import com.health.mental.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer>
{
    User findByEmail(String email);
}