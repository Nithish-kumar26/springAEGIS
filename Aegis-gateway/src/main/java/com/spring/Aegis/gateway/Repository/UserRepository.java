package com.spring.Aegis.gateway.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.Aegis.gateway.Entity.User;

public interface UserRepository  extends JpaRepository<User, Long> {
    User findByUsername(String username);
 
	

	
}
