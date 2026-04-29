package com.example.ARACHATBOT.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ARACHATBOT.Entity.RMSReportDetails;
import com.example.ARACHATBOT.Repository.RMSReportDetailsRepository;
import com.example.ARACHATBOT.Service.RMSReportDetailsService;

@Service
public class RMSReportDetailsServiceIMPL implements RMSReportDetailsService {

    private final RMSReportDetailsRepository repository;

    @Autowired
    public RMSReportDetailsServiceIMPL(RMSReportDetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<RMSReportDetails> getSubGroupName(String subGroupName) {
        return repository.findBySubGroupName(subGroupName);
    }
}