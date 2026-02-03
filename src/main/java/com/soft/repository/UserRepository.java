package com.soft.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.soft.entity.Users;
import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {
	
	boolean existsByEmail(String email);
	
	public Optional<Users> findByEmail(String email);

}
