package com.example.ARACHATBOT.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "organization_details")
public class CountryEntity {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int orgId;

	    @Column(name = "country_name")
	    private String countryName;

	    @Column(name = "operator_name")
	    private String operatorName;

	    @Column(name = "created_date_time")
	    private LocalDateTime createdDateTime;

	    @Column(name = "tapCode")
	    private String tapCode;

	    @Column(name = "is_home")
	    private String isHome;

	    @Column(name = "region_id")
	    private Integer regionId;

	    @Column(name = "mcc")
	    private String mcc;
	
	
}
