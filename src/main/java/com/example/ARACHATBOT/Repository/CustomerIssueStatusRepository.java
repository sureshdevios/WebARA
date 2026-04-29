package com.example.ARACHATBOT.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ARACHATBOT.Entity.CustomerIssueStatusEntity;

@Repository
public interface CustomerIssueStatusRepository extends JpaRepository<CustomerIssueStatusEntity, Integer> {


	CustomerIssueStatusEntity findByIssueStatusAndMsisdn(String issueStatus, String msisdn);
	
	@Query(value = """
			SELECT
			    DATE_FORMAT(date, '%Y-%m') as month,
			    COUNT(*) as totalIssues,
			    SUM(CASE WHEN LOWER(issue_status) = 'yes' THEN 1 ELSE 0 END) as resolvedIssues,
			    SUM(CASE WHEN LOWER(issue_status) = 'no' THEN 1 ELSE 0 END) as unresolvedIssues
			FROM customer_issues
			WHERE date BETWEEN :fromDate AND :toDate
			GROUP BY DATE_FORMAT(date, '%Y-%m')
			ORDER BY month
			""", nativeQuery = true)
	List<Object[]> getMonthlyTrend(String fromDate, String toDate);

	@Query(value = """
			SELECT
			    COUNT(*) as totalIssues,

			    SUM(CASE
			        WHEN LOWER(issue_status) = 'yes' THEN 1
			        ELSE 0
			    END) as resolvedIssues,

			    SUM(CASE
			        WHEN LOWER(issue_status) = 'in_progress' THEN 1
			        ELSE 0
			    END) as inProgressIssues,

			    SUM(CASE
			        WHEN LOWER(issue_status) = 'no' THEN 1
			        ELSE 0
			    END) as unresolvedIssues

			FROM customer_issues
			""", nativeQuery = true)
	Object[] getDashboardSummary();
	
	@Query(value = """
	        SELECT 
	            country,
	            COUNT(*) as totalIssues
	        FROM customer_issues
	        WHERE LOWER(service) = LOWER(:service)
	        GROUP BY country
	        ORDER BY totalIssues DESC
	        """, nativeQuery = true)
	List<Object[]> getCountryWiseIssues(String service);
	
	@Query(value = """
	        SELECT 
	            service,
	            COUNT(*) as totalIssues,
	            SUM(CASE WHEN LOWER(issue_status) = 'yes' THEN 1 ELSE 0 END) as resolvedIssues
	        FROM customer_issues
	        GROUP BY service
	        ORDER BY totalIssues DESC
	        """, nativeQuery = true)
	List<Object[]> getServiceWiseData();
	
	
//	  @Query(value = "SELECT COUNT(*) FROM customer_issues", nativeQuery = true)
//	    long getTotalIssues();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status = 'yes'", nativeQuery = true)
//	    long getResolvedIssues();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status = 'no'", nativeQuery = true)
//	    long getUnresolvedIssues();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status = 'Inprogress'", nativeQuery = true)
//	    long getInProgressIssues();
//
//
//	    // TODAY
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE DATE(date) = CURDATE()", nativeQuery = true)
//	    long getTodayTotal();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='yes' AND DATE(date)=CURDATE()", nativeQuery = true)
//	    long getTodayResolved();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='no' AND DATE(date)=CURDATE()", nativeQuery = true)
//	    long getTodayUnresolved();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='Inprogress' AND DATE(date)=CURDATE()", nativeQuery = true)
//	    long getTodayInProgress();
//
//
//	    // YESTERDAY
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE DATE(date) = CURDATE() - INTERVAL 1 DAY", nativeQuery = true)
//	    long getYesterdayTotal();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='yes' AND DATE(date)=CURDATE() - INTERVAL 1 DAY", nativeQuery = true)
//	    long getYesterdayResolved();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='no' AND DATE(date)=CURDATE() - INTERVAL 1 DAY", nativeQuery = true)
//	    long getYesterdayUnresolved();
//
//	    @Query(value = "SELECT COUNT(*) FROM customer_issues WHERE issue_status='Inprogress' AND DATE(date)=CURDATE() - INTERVAL 1 DAY", nativeQuery = true)
//	    long getYesterdayInProgress();
	
//	@Query(value = """
//		    SELECT 
//		        COUNT(*) as total,
//		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'yes' THEN 1 END), 0) as resolved,
//		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'no' THEN 1 END), 0) as unresolved,
//		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'inprogress' THEN 1 END), 0) as inprogress
//		    FROM customer_issues
//		    WHERE DATE(date) = :date
//		""", nativeQuery = true)
//		Object getCountsByDate(@Param("date") LocalDate date);
	
	@Query(value = """
		    SELECT 
		        COUNT(*) as total,
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'yes' THEN 1 END), 0),
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'no' THEN 1 END), 0),
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'inprogress' THEN 1 END), 0)
		    FROM customer_issues
		""", nativeQuery = true)
		Object getOverallCounts();
	@Query(value = """
		    SELECT 
		        COUNT(*) as total,
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'yes' THEN 1 END), 0),
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'no' THEN 1 END), 0),
		        COALESCE(SUM(CASE WHEN LOWER(issue_status) = 'inprogress' THEN 1 END), 0)
		    FROM customer_issues
		    WHERE DATE(date) = :date
		""", nativeQuery = true)
		Object getCountsByDate(@Param("date") LocalDate date);
}
