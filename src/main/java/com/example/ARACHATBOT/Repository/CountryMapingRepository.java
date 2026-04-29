package com.example.ARACHATBOT.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.CountryEntity;

@Repository
public interface CountryMapingRepository extends JpaRepository<CountryEntity, Integer>{
	@Query("SELECT DISTINCT c.countryName FROM CountryEntity c ORDER BY c.countryName")
	List<String> findDistinctCountries();
	
	@Query("SELECT DISTINCT c.operatorName FROM CountryEntity c WHERE c.countryName = :country ORDER BY c.operatorName")
	List<String> findOperatorsByCountry(@Param("country") String country);
	
	
	List<CountryEntity> findByCountryName(String countryName);
}
