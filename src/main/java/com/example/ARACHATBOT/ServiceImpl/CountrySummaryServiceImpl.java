package com.example.ARACHATBOT.ServiceImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ARACHATBOT.Entity.CountryEntity;
import com.example.ARACHATBOT.Repository.CountryMapingRepository;
import com.example.ARACHATBOT.Service.CountrySummaryService;

@Service
public class CountrySummaryServiceImpl implements CountrySummaryService{

	@Autowired
	CountryMapingRepository countryMapingRepository;
	
	
	@Override
	public List<Map<String, String>> getCountryList() {
		// TODO Auto-generated method stub
		List<String> countries = countryMapingRepository.findDistinctCountries();

	    List<Map<String, String>> response = new ArrayList<>();

	    for (String country : countries) {
	        Map<String, String> map = new HashMap<>();
	        map.put("country", country);
	        response.add(map);
	    }

	    return response;
	}
	
	@Override
	public List<Map<String, String>> getOperatorsByCountry(String country) {

	    List<String> operators = countryMapingRepository.findOperatorsByCountry(country);

	    List<Map<String, String>> response = new ArrayList<>();

	    for (String operator : operators) {
	        Map<String, String> map = new HashMap<>();
	        map.put("operator", operator);
	        response.add(map);
	    }

	    return response;
	}

	@Override
	public List<CountryEntity> getCountryListByName(String countryByName) {
		// TODO Auto-generated method stub
		List<CountryEntity> dataBycountry = countryMapingRepository.findByCountryName(countryByName);
			
		return dataBycountry;
	}

}
