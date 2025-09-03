package com.prointern.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.prointern.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	@Query(value="select * from user where email=?1",nativeQuery=true)
	User getUserByEmail(String email);
}
