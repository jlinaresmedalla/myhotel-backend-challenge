package com.myhotel.template.controllers;

import com.myhotel.template.models.ApiResponse;
import com.myhotel.template.models.DomainStatsResult;
import com.myhotel.template.models.WeightedKpiResult;
import com.myhotel.template.services.interfaces.IKpiService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class KpiControllerTest {

    private final IKpiService kpiService = Mockito.mock(IKpiService.class);
    private final KpiController controller = new KpiController(kpiService);

    @Test
    @DisplayName("getWeightedAverageScore returns ApiResponse with data from service")
    void getWeightedAverageScore() {
        List<WeightedKpiResult> data = List.of(new WeightedKpiResult<>("Hotel A", 8.2));
        when(kpiService.getWeightedAverageScore()).thenReturn(data);

        ResponseEntity<ApiResponse<List<WeightedKpiResult>>> response = controller.getWeightedAverageScore();

        assertEquals(200, response.getStatusCode().value());
        ApiResponse<List<WeightedKpiResult>> body = response.getBody();
        assertTrue(body.success());
        assertNotNull(body.data());
        assertEquals("Hotel A", body.data().get(0).hotelName());
        verify(kpiService).getWeightedAverageScore();
    }

    @Test
    @DisplayName("getEmailDomainStats returns ApiResponse with stats from service")
    void getEmailDomainStats() {
        List<DomainStatsResult> stats = List.of(new DomainStatsResult<>("gmail.com", 10L));
        when(kpiService.getEmailDomainStats()).thenReturn(stats);

        ResponseEntity<ApiResponse<List<DomainStatsResult>>> response = controller.getEmailDomainStats();

        assertEquals(200, response.getStatusCode().value());
        ApiResponse<List<DomainStatsResult>> body = response.getBody();
        assertTrue(body.success());
        assertEquals(1, body.data().size());
        assertEquals("gmail.com", body.data().get(0).domain());
        verify(kpiService).getEmailDomainStats();
    }
}
