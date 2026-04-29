package com.example.ARACHATBOT.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.example.ARACHATBOT.Dto.CountryIssueDTO;
import com.example.ARACHATBOT.Dto.DashboardSummaryDTO;
import com.example.ARACHATBOT.Dto.FilterDTO;
import com.example.ARACHATBOT.Dto.IssueSummaryDto;
import com.example.ARACHATBOT.Dto.ServiceWiseDTO;
import com.example.ARACHATBOT.Entity.NotificationEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;

public interface UserDashboardService {

//	IssueSummaryDto getMonthlySummary(String month);
	
	List<IssueSummaryDto> getMonthlyTrend(String fromDate, String toDate);
	DashboardSummaryDTO getDashboardSummary();
	List<CountryIssueDTO> getCountryWiseIssues(String service);
	List<ServiceWiseDTO> getServiceWiseSummary();
	
    UserDataEntity saveUser(UserDataEntity user);

    Optional<UserDataEntity> getByImsi(String imsi);
    Optional<UserDataEntity> getByMsisdn(String msisdn);

    UserDataEntity updateUser(int id, UserDataEntity user);

    void deleteUser(int id);
    
    
   public String insertNotification(NotificationEntity notifcatioEntity);
   
   Map<String, Object> getNotificationsData();
   
   Map<String, Object> getDashboardData(FilterDTO filterDTO);
}
