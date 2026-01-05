package com.jsp.ecommerce_rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.ecommerce_rest_api.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer>{

	boolean existsById(String adminEmail);

	
}
