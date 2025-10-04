package com.adem.vetements.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.adem.vetements.entities.User;
public interface UserRepository extends JpaRepository<User, Long> {
User findByUsername (String username);
}
