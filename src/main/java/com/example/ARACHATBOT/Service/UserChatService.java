package com.example.ARACHATBOT.Service;

import java.util.List;
import java.util.Map;

import com.example.ARACHATBOT.Entity.ActiveUsersEntity;
import com.example.ARACHATBOT.Entity.CustomerIssueStatusEntity;
import com.example.ARACHATBOT.Entity.UserChatEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;

public interface UserChatService {

	   ActiveUsersEntity insertActiveUser(ActiveUsersEntity user);

	    List<ActiveUsersEntity> getAll();

	    ActiveUsersEntity getById(Long id);

	    ActiveUsersEntity update(Long id, ActiveUsersEntity user);

	    void delete(int id);

	    void incrementUsers(Long id);
	    
	    Map<String, Object> insertUserData(UserDataEntity request);

	    Map<String, Object> insertChatHistory(UserChatEntity request, String issueStatus);
	    
	    CustomerIssueStatusEntity saveIssuesStatus(CustomerIssueStatusEntity issue);
	    
	    String insertCustomerData(CustomerIssueStatusEntity issueStatusEntity);
	    
	    String updateCustomerClose(CustomerIssueStatusEntity issueStatusEntity);
	    
	    String updateCustomerFinal(CustomerIssueStatusEntity issueStatusEntity);
	
}
