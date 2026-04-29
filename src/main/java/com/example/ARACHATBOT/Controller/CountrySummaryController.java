package com.example.ARACHATBOT.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ARACHATBOT.Entity.CountryEntity;
import com.example.ARACHATBOT.Service.CountrySummaryService;

import jakarta.websocket.server.PathParam;


@RestController
@RequestMapping("/CountrySummaryController")
public class CountrySummaryController {
	
	@Autowired
	CountrySummaryService countrySummaryService;
	
	
	@GetMapping("/countries")
	public List<Map<String, String>> getCountries() {
		return countrySummaryService.getCountryList();
	}
	
	@GetMapping("/operators")
	public List<Map<String, String>> getOperators(@RequestParam String country) {
	    return countrySummaryService.getOperatorsByCountry(country);
	}
	
	@GetMapping("/getCountryByName/{countryByName}")
	public List<CountryEntity> getCountriesByName(@PathVariable String countryByName) {
		return countrySummaryService.getCountryListByName(countryByName);
	}

}
