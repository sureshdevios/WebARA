package com.example.ARACHATBOT.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "active_users")
public class ActiveUsersEntity {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "sno")
	    private int id;

	    @Column(name = "country_name")
	    private String countryName;

	    @Column(name = "active_users")
	    private Integer activeUsers;

	    @Column(name = "cc")
	    private String cc;

	    @Column(name = "countryCode")
	    private Integer countryCode;
	
	
   }
