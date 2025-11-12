package com.myhotel.template.controllers;

import com.myhotel.template.models.ApiResponse;
import com.myhotel.template.models.DomainStatsResult;
import com.myhotel.template.models.WeightedKpiResult;
import com.myhotel.template.services.interfaces.IKpiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/kpi")
public class KpiController {

    private final IKpiService service;

    public KpiController(IKpiService service) {
        this.service = service;
    }

    @GetMapping("/average-score")
    public ResponseEntity<ApiResponse<List<WeightedKpiResult>>> getWeightedAverageScore() {
        return ResponseEntity.ok(ApiResponse.success(service.getWeightedAverageScore()));
    }

    @GetMapping("/email-domain-stats")
    public ResponseEntity<ApiResponse<List<DomainStatsResult>>> getEmailDomainStats() {
        return ResponseEntity.ok(ApiResponse.success(service.getEmailDomainStats()));
    }

}
