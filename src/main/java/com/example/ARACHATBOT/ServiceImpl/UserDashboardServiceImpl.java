package com.example.ARACHATBOT.ServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.ARACHATBOT.Dto.CountryIssueDTO;
import com.example.ARACHATBOT.Dto.DashboardSummaryDTO;
import com.example.ARACHATBOT.Dto.FilterDTO;
import com.example.ARACHATBOT.Dto.IssueSummaryDto;
import com.example.ARACHATBOT.Dto.ServiceWiseDTO;
import com.example.ARACHATBOT.Entity.NotificationEntity;
import com.example.ARACHATBOT.Entity.UserDataEntity;
import com.example.ARACHATBOT.Repository.CustomerIssueStatusRepository;
import com.example.ARACHATBOT.Repository.NotificationRepository;
import com.example.ARACHATBOT.Repository.UserDataRepository;
import com.example.ARACHATBOT.Service.UserDashboardService;

@Service
public class UserDashboardServiceImpl implements UserDashboardService {

	@Autowired
	private CustomerIssueStatusRepository repository;

	@Autowired
	private UserDataRepository userDataRepository;
	@Autowired
	private NotificationRepository notificationRepository;

//    @Override
//    public IssueSummaryDto getMonthlySummary(String month) {
//
//        Object[] result = repository.getMonthlySummary(month);
//
//        long total = result[0] != null ? ((Number) result[0]).longValue() : 0;
//        long resolved = result[1] != null ? ((Number) result[1]).longValue() : 0;
//        long unresolved = result[2] != null ? ((Number) result[2]).longValue() : 0;
//
//        return new IssueSummaryDto(total, resolved, unresolved);
//    }
	@Override
	public List<IssueSummaryDto> getMonthlyTrend(String fromDate, String toDate) {

		List<Object[]> results = repository.getMonthlyTrend(fromDate, toDate);

		List<IssueSummaryDto> response = new ArrayList<>();

		for (Object[] row : results) {

			String month = (String) row[0];
			long total = ((Number) row[1]).longValue();
			long resolved = ((Number) row[2]).longValue();
			long unresolved = ((Number) row[3]).longValue();

			double percentage = 0;
			if (total > 0) {
				percentage = (resolved * 100.0) / total;
			}

			response.add(new IssueSummaryDto(month, total, resolved, unresolved, Math.round(percentage * 100.0) / 100.0 // round
																														// to
																														// 2
																														// decimals
			));
		}

		return response;
	}

	@Override
	public DashboardSummaryDTO getDashboardSummary() {

		Object[] result = repository.getDashboardSummary();

		long total = result[0] != null ? ((Number) result[0]).longValue() : 0;
		long resolved = result[1] != null ? ((Number) result[1]).longValue() : 0;
		long inProgress = result[2] != null ? ((Number) result[2]).longValue() : 0;
		long unresolved = result[3] != null ? ((Number) result[3]).longValue() : 0;

		return new DashboardSummaryDTO(total, resolved, inProgress, unresolved);
	}

	@Override
	public List<CountryIssueDTO> getCountryWiseIssues(String service) {

		List<Object[]> results = repository.getCountryWiseIssues(service);

		List<CountryIssueDTO> response = new ArrayList<>();

		for (Object[] row : results) {
			String country = (String) row[0];
			long total = ((Number) row[1]).longValue();

			response.add(new CountryIssueDTO(country, total));
		}

		return response;
	}

	@Override
	public List<ServiceWiseDTO> getServiceWiseSummary() {

		List<Object[]> results = repository.getServiceWiseData();

		List<ServiceWiseDTO> response = new ArrayList<>();

		for (Object[] row : results) {

			String service = (String) row[0];
			long total = ((Number) row[1]).longValue();
			long resolved = ((Number) row[2]).longValue();

			double percentage = 0;
			if (total > 0) {
				percentage = (resolved * 100.0) / total;
			}

			response.add(new ServiceWiseDTO(service, total, resolved, Math.round(percentage)));
		}

		return response;
	}

	@Override
	public UserDataEntity saveUser(UserDataEntity user) {
		return userDataRepository.save(user);
	}

	@Override
	public Optional<UserDataEntity> getByImsi(String imsi) {
		return userDataRepository.findByImsi(imsi);
	}

	@Override
	public Optional<UserDataEntity> getByMsisdn(String msisdn) {
		return userDataRepository.findByMsisdn(msisdn);
	}

	@Override
	public UserDataEntity updateUser(int id, UserDataEntity user) {

		UserDataEntity existing = userDataRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found"));

		existing.setMsisdn(user.getMsisdn());
		existing.setCountry(user.getCountry());
		existing.setImsi(user.getImsi());
		existing.setSubscriberType(user.getSubscriberType());
		existing.setRoamingStatus(user.getRoamingStatus());
		existing.setRoamingIssue(user.getRoamingIssue());
		existing.setAccountBalance(user.getAccountBalance());
		existing.setHandsetType(user.getHandsetType());
		existing.setHandsetBlocked(user.getHandsetBlocked());
		existing.setVisitedNetwork(user.getVisitedNetwork());
		existing.setServiceStatus(user.getServiceStatus());
		existing.setRoamingPackName(user.getRoamingPackName());
		existing.setVisitedCountry(user.getVisitedCountry());
		existing.setVisitedNetworkType(user.getVisitedNetworkType());

		return userDataRepository.save(existing);
	}

	@Override
	public void deleteUser(int id) {
		userDataRepository.deleteById(id);
	}

	@Override
	public String insertNotification(NotificationEntity notifcatioEntity) {
		// TODO Auto-generated method stub
		notificationRepository.save(notifcatioEntity);
		return "Notification Data inserted Successfully";
	}

	@Override
	public Map<String, Object> getNotificationsData() {

		NotificationEntity entity = notificationRepository.findTopByOrderByIdDesc();

		List<Map<String, Object>> dataList = new ArrayList<>();

		Map<String, Object> inApp = new HashMap<>();
		inApp.put("label", "In App");
		inApp.put("count", entity.getInAppCount());
		inApp.put("icon", "");
		dataList.add(inApp);

		Map<String, Object> sms = new HashMap<>();
		sms.put("label", "SMS");
		sms.put("count", entity.getSmsCount());
		sms.put("icon", "");
		dataList.add(sms);

		Map<String, Object> response = new HashMap<>();
		response.put("status", "SUCCESS");
		response.put("data", dataList);

		return response;
	}

	@Override
	public Map<String, Object> getDashboardData(FilterDTO filterDTO) {
		
		String startDate = filterDTO.getStartDate();

		LocalDate today = LocalDate.now();
		LocalDate yesterday = LocalDate.now().minusDays(1);

		Object[] overall = (Object[]) repository.getOverallCounts();

		Object[] todayData = (Object[]) repository.getCountsByDate(today);
		Object[] yesterdayData = (Object[]) repository.getCountsByDate(yesterday);

		long total = getValue(overall[0]);
		long resolved = getValue(overall[1]);
		long unresolved = getValue(overall[2]);
		long inProgress = getValue(overall[3]);

		long tTotal = getValue(todayData[0]);
		long tResolved = getValue(todayData[1]);
		long tUnresolved = getValue(todayData[2]);
		long tInProgress = getValue(todayData[3]);

		long yTotal = getValue(yesterdayData[0]);
		long yResolved = getValue(yesterdayData[1]);
		long yUnresolved = getValue(yesterdayData[2]);
		long yInProgress = getValue(yesterdayData[3]);

		List<Map<String, Object>> data = new ArrayList<>();

		data.add(build("Total Issues", total, tTotal, yTotal));
		data.add(build("Resolved Issues", resolved, tResolved, yResolved));
		data.add(build("In Progress Issues", inProgress, tInProgress, yInProgress));
		data.add(build("Unresolved Issues", unresolved, tUnresolved, yUnresolved));

		return Map.of("status", "SUCCESS", "data", data);
	}

	private Map<String, Object> build(String label, long totalCount, long today, long yesterday) {

		double change = (yesterday == 0) ? (today > 0 ? 100 : 0) : ((double) (today - yesterday) / yesterday) * 100;

		return Map.of("label", label, "count", format(totalCount), // ✅ FULL COUNT
				"change", (change >= 0 ? "+" : "") + String.format("%.1f", change) + "% from yesterday", "icon", "");
	}

	private long getValue(Object obj) {
		return obj == null ? 0 : ((Number) obj).longValue();
	}

	private String format(long val) {
		return val >= 1000 ? (val / 1000) + "k" : String.valueOf(val);
	}
}
