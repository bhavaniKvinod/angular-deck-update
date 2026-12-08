package com.htc.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.jobportal.entity.Token;
import java.util.List;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

	@Query("select t from Token t join User u on t.user.id=u.id where u.id=:userid and (t.isExpired=false or t.isRevoked=false)")
	List<Token> findAllValidTokensByUser(Long userid);
	
	Optional<Token> findByJwttoken(String jwttoken);
	
	
}
