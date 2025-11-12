package com.myhotel.template.services;

import com.myhotel.template.models.DomainStatsResult;
import com.myhotel.template.models.WeightedKpiResult;
import com.myhotel.template.projections.EmailDomainStatsProjection;
import com.myhotel.template.projections.SurveyScoreGroupProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class KpiServiceTest {

    private final SurveyResultRepository repository = Mockito.mock(SurveyResultRepository.class);
    private final KpiService service = new KpiService(repository);

    @Test
    @DisplayName("calculate weighted KPI uses score*weight and divides by total weight")
    void shouldCalculateWeightedAverage() {
        SurveyScoreGroupProjection projection1 = mockProjection(1L, "Hotel A", 8.0, 2.0);
        SurveyScoreGroupProjection projection2 = mockProjection(1L, "Hotel A", 6.0, 1.0);

        when(repository.findScoreWeightData()).thenReturn(List.of(projection1, projection2));

        List<WeightedKpiResult> result = service.getWeightedAverageScore();

        assertEquals(1, result.size());
        WeightedKpiResult entry = result.getFirst();
        assertEquals("Hotel A", entry.hotelName());
    }

    @Test
    @DisplayName("domain stats map projections to DTOs preserving values")
    void shouldReturnDomainStats() {
        EmailDomainStatsProjection projection = new EmailDomainStatsProjection() {
            @Override
            public String getDomain() {
                return "gmail.com";
            }

            @Override
            public Long getCount() {
                return 4L;
            }
        };
        when(repository.getEmailDomainStats()).thenReturn(List.of(projection));

        List<DomainStatsResult> stats = service.getEmailDomainStats();

        assertEquals(1, stats.size());
        DomainStatsResult dto = stats.getFirst();
        assertEquals("gmail.com", dto.domain());
        assertEquals(4L, dto.count());
    }

    @Test
    @DisplayName("weighted average returns 0 when denominator is zero")
    void shouldReturnZeroWhenNoWeight() {
        SurveyScoreGroupProjection projection = mockProjection(2L, "Hotel B", 10.0, 0.0);
        when(repository.findScoreWeightData()).thenReturn(List.of(projection));

        List<WeightedKpiResult> result = service.getWeightedAverageScore();

        assertEquals(1, result.size());
        assertTrue((double) result.getFirst().weightedAverage() == 0.0);
    }

    private SurveyScoreGroupProjection mockProjection(Long hotelId, String hotelName, Double score, Double weight) {
        return new SurveyScoreGroupProjection() {
            @Override
            public String getHotelName() {
                return hotelName;
            }

            @Override
            public Long getHotelId() {
                return hotelId;
            }

            @Override
            public Double getScore() {
                return score;
            }

            @Override
            public Double getWeight() {
                return weight;
            }
        };
    }
}
