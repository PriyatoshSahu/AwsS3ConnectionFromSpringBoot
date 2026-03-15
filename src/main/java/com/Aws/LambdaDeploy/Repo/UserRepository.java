package com.Aws.LambdaDeploy.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Aws.LambdaDeploy.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	boolean existsByEmail(String email);

}
