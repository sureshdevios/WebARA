package com.example.ARACHATBOT.Controller;

import java.util.List;
import java.util.Map;

import javax.management.Notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ARACHATBOT.Dto.CountryIssueDTO;
import com.example.ARACHATBOT.Dto.DashboardSummaryDTO;
import com.example.ARACHATBOT.Dto.FilterDTO;
import com.example.ARACHATBOT.Dto.IssueSummaryDto;
import com.example.ARACHATBOT.Entity.NotificationEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;
import com.example.ARACHATBOT.Service.UserDashboardService;

@RestController
@RequestMapping("/UserDasboardController")
public class UserDasboardController {

	@Autowired
	UserDashboardService dashboardService;

//	@GetMapping("/monthlySummary")
//	public IssueSummaryDto getMonthlySummary(@RequestParam String month) {
//	    return dashboardService.getMonthlySummary(month);
//	}
	@GetMapping("/monthly-trend")
	public List<IssueSummaryDto> getMonthlyTrend(@RequestParam String fromDate, @RequestParam String toDate) {

		return dashboardService.getMonthlyTrend(fromDate, toDate);
	}

	@GetMapping("/dashboard-summary")
	public DashboardSummaryDTO getDashboardSummary() {
		return dashboardService.getDashboardSummary();
	}

	@GetMapping("/country-wise-issues")
	public List<CountryIssueDTO> getCountryWiseIssues(@RequestParam String service) {

		return dashboardService.getCountryWiseIssues(service);
	}

	@PostMapping("/saveUserData")
	public UserDataEntity saveUser(@RequestBody UserDataEntity user) {
		return dashboardService.saveUser(user);
	}

	@GetMapping("/getUserDataByImsi/{imsi}")
	public UserDataEntity getByImsi(@PathVariable String imsi) {
		return dashboardService.getByImsi(imsi)
				.orElseThrow(() -> new RuntimeException("User not found with IMSI: " + imsi));
	}

	@GetMapping("/getUserDataByMsisdn/{msisdn}")
	public UserDataEntity getByMsisdn(@PathVariable String msisdn) {
		return dashboardService.getByMsisdn(msisdn)
				.orElseThrow(() -> new RuntimeException("User not found with MSISDN: " + msisdn));
	}

	@PutMapping("/updateUserData/{id}")
	public UserDataEntity updateUser(@PathVariable int id, @RequestBody UserDataEntity user) {

		return dashboardService.updateUser(id, user);
	}

	@DeleteMapping("/deleteUserData/{id}")
	public String deleteUser(@PathVariable int id) {
		dashboardService.deleteUser(id);
		return "User deleted successfully with ID: " + id;
	}

	@PostMapping("/insertNotification")
	public String insrtNotification(@RequestBody NotificationEntity notifcatioEntity) {

		String response = dashboardService.insertNotification(notifcatioEntity);

		return response;

	}

	// Total Notifications
	@GetMapping("/getNotificationData")
	public Map<String, Object> getNotifications() {

		return dashboardService.getNotificationsData();

	}

	//Customer Issues Summary Dashboard
	@GetMapping("/customerIssuesSummary")
	public ResponseEntity<?> getDashboard(@RequestBody FilterDTO filterdto) {
		return ResponseEntity.ok(dashboardService.getDashboardData(filterdto));
	}

}
