package com.example.ARACHATBOT.Controller;

import java.util.List;
import java.util.Map;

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

import com.example.ARACHATBOT.Entity.ActiveUsersEntity;
import com.example.ARACHATBOT.Entity.CustomerIssueStatusEntity;
import com.example.ARACHATBOT.Entity.UserChatEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;
import com.example.ARACHATBOT.Service.UserChatService;

@RestController
@RequestMapping("/UserChatController")
public class UserChatController {
	@Autowired
	private UserChatService userChatService;

	@PostMapping("/insertActiveUser")
	public ActiveUsersEntity insertActiveUser(@RequestBody ActiveUsersEntity user) {
		return userChatService.insertActiveUser(user);
	}

	@GetMapping("/getAllActiveUsers")
	public List<ActiveUsersEntity> getAll() {
		return userChatService.getAll();
	}

	@GetMapping("/getActiveUser/{id}")
	public ActiveUsersEntity getById(@PathVariable Long id) {
		return userChatService.getById(id);
	}

	@PutMapping("/{id}")
	public ActiveUsersEntity update(@PathVariable Long id, @RequestBody ActiveUsersEntity user) {
		return userChatService.update(id, user);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		userChatService.delete(id);
		return "Deleted successfully";
	}

	@PutMapping("/increment/{id}")
	public String incrementUsers(@PathVariable Long id) {
		userChatService.incrementUsers(id);
		return "Active users incremented";
	}

	@PostMapping("/insertUserData")
	public ResponseEntity<?> insertUserData(@RequestBody UserDataEntity request) {

		if (request.getCountry() == null || request.getMsisdn() == null) {
			return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Missing required fields"));
		}

		return ResponseEntity.ok(userChatService.insertUserData(request));
	}

	@PostMapping("/insertChatHistory")
	public ResponseEntity<?> insertChatHistory(@RequestBody UserChatEntity request, @RequestParam String issueStatus) {

		if (request.getFlowId() == null || request.getMsisdn() == null) {
			return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Missing required fields"));
		}

		return ResponseEntity.ok(userChatService.insertChatHistory(request, issueStatus));
	}

	@PostMapping("/insertIssueStatus")
	public CustomerIssueStatusEntity insertIssueStatus(@RequestBody CustomerIssueStatusEntity user) {
		return userChatService.saveIssuesStatus(user);
	}
// Save data in Customer Issue Table First
	@PostMapping("/insertCustomerData")
	public String insertCustomerData(@RequestBody CustomerIssueStatusEntity issueStatusEntity) {

		String responce = userChatService.insertCustomerData(issueStatusEntity);

		return responce;

	}
	@PostMapping("/updateCustomerClose")
	public String updateCustomerData(@RequestBody CustomerIssueStatusEntity issueStatusEntity) {

		String response = userChatService.updateCustomerClose(issueStatusEntity);

		return response;

	}
	@PostMapping("/updateCustomerFinal")
	public String updateCustomerFinal(@RequestBody CustomerIssueStatusEntity issueStatusEntity) {

		String response = userChatService.updateCustomerFinal(issueStatusEntity);

		return response;

	}
	
	

}
