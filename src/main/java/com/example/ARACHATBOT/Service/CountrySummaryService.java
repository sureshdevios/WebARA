package com.example.ARACHATBOT.Service;

import java.util.List;
import java.util.Map;

import com.example.ARACHATBOT.Entity.CountryEntity;

public interface CountrySummaryService {

	List<Map<String, String>> getCountryList();
	
	List<Map<String, String>> getOperatorsByCountry(String country);
	
	List<CountryEntity> getCountryListByName(String countryByName);
}
