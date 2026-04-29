package com.example.ARACHATBOT.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.UserDataEntity;

@Repository
public interface UserDataRepository extends JpaRepository<UserDataEntity, Integer>{

	Optional<UserDataEntity> findByMsisdnAndCountry(String msisdn, String country);
	
	   Optional<UserDataEntity> findByImsi(String imsi);

	    Optional<UserDataEntity> findByMsisdn(String msisdn);
	    
	    Optional<UserDataEntity> findById(int id);
	    Optional<UserDataEntity> deleteById(int id);
	    
	    
}
