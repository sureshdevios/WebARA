package com.example.ARACHATBOT.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.ARACHATBOT.Entity.RMSReportDetails; 
import com.example.ARACHATBOT.Service.RMSReportDetailsService;

@RestController
@RequestMapping("/rms-report")
public class RMSReportDetailsController {

    private final RMSReportDetailsService service;

    @Autowired
    public RMSReportDetailsController(RMSReportDetailsService service) {
        this.service = service;
    }

    @GetMapping("/subgroup/{name}")
    public List<RMSReportDetails> getBySubGroupName(@PathVariable String name) {
        return service.getSubGroupName(name);
    }
}