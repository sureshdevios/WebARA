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
@Table(name = "user_data")
public class UserDataEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sno")
	private int id;

	@Column(name = "msisdn")
	private String msisdn;

	@Column(name = "country")
	private String country;

	@Column(name = "imsi")
	private String imsi;

	@Column(name = "subscriber_type")
	private String subscriberType;

	@Column(name = "roaming_status")
	private String roamingStatus;

	@Column(name = "roaming_issue")
	private String roamingIssue;

	@Column(name = "account_balance")
	private String accountBalance;

	@Column(name = "handset_type")
	private String handsetType;

	@Column(name = "handset_blocked")
	private String handsetBlocked;

	@Column(name = "visited_network")
	private String visitedNetwork;

	@Column(name = "service_status")
	private String serviceStatus;

	@Column(name = "roaming_pack_name")
	private String roamingPackName;

	@Column(name = "visited_country")
	private String visitedCountry;

	@Column(name = "visited_network_type")
	private String visitedNetworkType;
}
