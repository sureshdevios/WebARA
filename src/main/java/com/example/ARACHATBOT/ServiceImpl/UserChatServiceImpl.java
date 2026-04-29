package com.example.ARACHATBOT.ServiceImpl;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ARACHATBOT.Entity.ActiveUsersEntity;
import com.example.ARACHATBOT.Entity.CustomerIssueStatusEntity;
import com.example.ARACHATBOT.Entity.UserChatEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;
import com.example.ARACHATBOT.Entity.UserIssueSummaryEntity;
import com.example.ARACHATBOT.Repository.ActiveUserRepository;
import com.example.ARACHATBOT.Repository.CustomerIssueStatusRepository;
import com.example.ARACHATBOT.Repository.UserChatRepository;
import com.example.ARACHATBOT.Repository.UserDataRepository;
import com.example.ARACHATBOT.Repository.UserIssueSummaryRepository;
import com.example.ARACHATBOT.Service.UserChatService;

@Service
public class UserChatServiceImpl implements UserChatService {

	@Autowired
	private UserDataRepository userDataRepository;

	@Autowired
	private ActiveUserRepository activeUserRepository;

	@Autowired
	private UserChatRepository userChatRepository;

	@Autowired
	private UserIssueSummaryRepository summaryRepository;

	@Autowired
	private CustomerIssueStatusRepository issueRepository;

	@Override
	public ActiveUsersEntity insertActiveUser(ActiveUsersEntity user) {
		return activeUserRepository.save(user);
	}

	@Override
	public List<ActiveUsersEntity> getAll() {
		return activeUserRepository.findAll();
	}

	@Override
	public ActiveUsersEntity getById(Long id) {
		return activeUserRepository.findById(null).orElseThrow(() -> new RuntimeException("User not found"));
	}

	@Override
	public ActiveUsersEntity update(Long id, ActiveUsersEntity user) {
		ActiveUsersEntity existing = getById(id);

		existing.setCountryName(user.getCountryName());
		existing.setActiveUsers(user.getActiveUsers());
		existing.setCc(user.getCc());
		existing.setCountryCode(user.getCountryCode());

		return activeUserRepository.save(existing);
	}

	@Override
	public void delete(int id) {
		activeUserRepository.deleteById(id);
	}

//    @Override
//    public void incrementUsers(Long id) {
//        int updated = activeUserRepository.incrementActiveUsers(id);
//        if (updated == 0) {
//            throw new RuntimeException("User not found for increment");
//        }
//    }

//	@Override
//	public Map<String, Object> insertUserData(UserDataEntity request) {
//
//		Map<String, Object> response = new HashMap<>();
//
//		Optional<UserDataEntity> existing = userDataRepository.findByMsisdnAndCountry(request.getMsisdn(),
//				request.getCountry());
//
//		if (existing.isPresent()) {
//			response.put("status", "exists");
//			response.put("message", "User already exists");
//			return response;
//		}
//
//		userDataRepository.save(request);
//
//		ActiveUsersEntity activeUser = activeUserRepository.findByCountryName(request.getCountry()).orElseGet(() -> {
//			ActiveUsersEntity newUser = new ActiveUsersEntity();
//			newUser.setCountryName(request.getCountry());
//			newUser.setActiveUsers(0);
//			return newUser;
//		});
//
//		activeUser.setActiveUsers(activeUser.getActiveUsers() + 1);
//		activeUserRepository.save(activeUser);
//
//		UserIssueSummaryEntity summary = summaryRepository.findTopBy().orElseGet(() -> {
//			UserIssueSummaryEntity s = new UserIssueSummaryEntity();
//			s.setTotalIssues(0);
//			s.setResolvedIssues(0);
//			s.setInProgressIssues(0);
//			s.setUnresolvedIssues(0);
//			return s;
//		});
//
//		summary.setTotalIssues(summary.getTotalIssues() + 1);
//		summaryRepository.save(summary);
//
//		response.put("status", "success");
//		response.put("message", "User inserted and counts updated");
//
//		return response;
//	}
	@Override
	public Map<String, Object> insertUserData(UserDataEntity request) {

		Map<String, Object> response = new HashMap<>();

		Optional<UserDataEntity> existing = userDataRepository.findByMsisdnAndCountry(request.getMsisdn(),
				request.getCountry());

		if (existing.isPresent()) {
			response.put("status", "exists");
			response.put("message", "User already exists");
			return response;
		}

		userDataRepository.save(request);
		response.put("message", "Sucess");
		return response;

	}

	@Override
	public Map<String, Object> insertChatHistory(UserChatEntity request, String issueStatus) {

		Map<String, Object> response = new HashMap<>();

		request.setCreatedAt(String.valueOf(System.currentTimeMillis()));
		userChatRepository.save(request);

		updateSummary(issueStatus);

		response.put("status", "success");
		response.put("message", "Chat history inserted and summary updated");

		return response;
	}

	private void updateSummary(String issueStatus) {

		UserIssueSummaryEntity summary = summaryRepository.findTopBy().orElseGet(() -> {
			UserIssueSummaryEntity s = new UserIssueSummaryEntity();
			s.setTotalIssues(0);
			s.setResolvedIssues(0);
			s.setInProgressIssues(0);
			s.setUnresolvedIssues(0);
			return s;
		});

		if ("yes".equalsIgnoreCase(issueStatus)) {
			summary.setResolvedIssues(summary.getResolvedIssues() + 1);
		} else {
			summary.setInProgressIssues(summary.getInProgressIssues() + 1);
			summary.setUnresolvedIssues(summary.getUnresolvedIssues() + 1);
		}

		summaryRepository.save(summary);
	}

	@Override
	public void incrementUsers(Long id) {
		// TODO Auto-generated method stub

	}

	@Override
	public CustomerIssueStatusEntity saveIssuesStatus(CustomerIssueStatusEntity issue) {
		return issueRepository.save(issue);
	}

	@Override
	public String insertCustomerData(CustomerIssueStatusEntity issueStatusEntity) {
		// TODO Auto-generated method stub
		LocalDateTime now = LocalDateTime.now();

		issueStatusEntity.setIssueStatus("InProgress");
		issueStatusEntity.setDate(now);
		issueRepository.save(issueStatusEntity);

		return "Inserted Success";
	}

	@Override
	public String updateCustomerClose(CustomerIssueStatusEntity issueStatusEntity) {
		// TODO Auto-generated method stub
		CustomerIssueStatusEntity existing = issueRepository.findByIssueStatusAndMsisdn("InProgress", issueStatusEntity.getMsisdn());
		existing.setIssueStatus("Pending");
		issueRepository.save(existing);
		return "Updated Sucess";
	}

	@Override
	public String updateCustomerFinal(CustomerIssueStatusEntity issueStatusEntity) {
		// TODO Auto-generated method stub
		CustomerIssueStatusEntity existing = issueRepository.findByIssueStatusAndMsisdn("InProgress", issueStatusEntity.getMsisdn());
		existing.setIssueStatus(issueStatusEntity.getIssueStatus());
		issueRepository.save(existing);
		return "Updated Sucess";
		
	}

}
