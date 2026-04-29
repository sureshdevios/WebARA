package com.example.ARACHATBOT.Repository;

import java.util.Optional;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.ActiveUsersEntity;

import jakarta.transaction.Transactional;

@Repository
public interface ActiveUserRepository extends JpaRepository<ActiveUsersEntity, Integer>{
	  // Increment active users by 1
//    @Modifying
//    @Transactional
//    @Query("UPDATE ActiveUser a SET a.activeUsers = a.activeUsers + 1 WHERE a.sno = :id")
//    int incrementActiveUsers(Long id);
    
//    public ActiveUsersEntity findById(Long id);
    
    Optional<ActiveUsersEntity> findByCountryName(String countryName);
}
