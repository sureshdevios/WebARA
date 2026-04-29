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
@Table(name = "chat_history")
public class UserChatEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long sno;

	@Column(name = "chat_id")
	private String chatId;

	@Column(name = "flow_id")
	private String flowId;

	@Column(name = "msisdn")
	private String msisdn;

	@Column(name = "annotation")
	private String annotation;

	@Column(name = "created_at")
	private String createdAt; 

	@Column(name = "message")
	private String message;

}
