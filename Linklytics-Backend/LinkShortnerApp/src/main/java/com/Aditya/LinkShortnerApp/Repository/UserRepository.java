package com.Aditya.LinkShortnerApp.Repository;

import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity , Long>
{
    Optional<UserEntity> findByEmail(String email);   // for login
    boolean existsByEmail(String email);
}
