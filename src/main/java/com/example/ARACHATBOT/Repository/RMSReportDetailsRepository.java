package com.example.ARACHATBOT.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jdbc.*;
import org.springframework.data.jpa.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.ARACHATBOT.Entity.RMSReportDetails;
import jakarta.transaction.Transactional;


@Repository
public interface RMSReportDetailsRepository 
        extends JpaRepository<RMSReportDetails, Integer> {

    List<RMSReportDetails> findBySubGroupName(String subGroupName);
}
