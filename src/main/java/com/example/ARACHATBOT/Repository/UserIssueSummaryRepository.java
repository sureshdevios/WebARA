package com.example.ARACHATBOT.Repository;

import java.util.Optional;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.UserIssueSummaryEntity;

@Repository
public interface UserIssueSummaryRepository extends JpaRepository<UserIssueSummaryEntity, Integer>{
	
//	@Query("SELECT s FROM UserIssueSummaryEntity s")
	Optional<UserIssueSummaryEntity> findTopBy();
}
