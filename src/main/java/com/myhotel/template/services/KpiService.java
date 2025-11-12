package com.myhotel.template.services;

import com.myhotel.template.models.DomainStatsResult;
import com.myhotel.template.models.WeightedKpiResult;
import com.myhotel.template.projections.SurveyScoreGroupProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import com.myhotel.template.services.interfaces.IKpiService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class KpiService implements IKpiService {

    private final SurveyResultRepository repository;

    public KpiService(SurveyResultRepository repository){
        this.repository = repository;
    }

    @Override
    public List<DomainStatsResult> getEmailDomainStats() {

        return repository.getEmailDomainStats().stream()
                .map(projection -> new DomainStatsResult(projection.getDomain(), projection.getCount())
                ).toList();
    }

    @Override
    public List<WeightedKpiResult> getWeightedAverageScore() {
        List<SurveyScoreGroupProjection> surveyData = repository.findScoreWeightData();
        Map<Long, List<SurveyScoreGroupProjection>> groupedByHotel = groupByHotel(surveyData);
        return groupedByHotel.values().stream()
                .map(projectionList -> calculateWeightedAverage(
                        projectionList.getFirst().getHotelName(),
                        projectionList))
                .toList();
    }

    private Map<Long, List<SurveyScoreGroupProjection>> groupByHotel(List<SurveyScoreGroupProjection> groupedScores) {
        return groupedScores.stream()
                .collect(Collectors.groupingBy(SurveyScoreGroupProjection::getHotelId));
    }

    /**
     * Calcula el promedio ponderado de las puntuaciones para un hotel dado, utilizando la fórmula:
     *
     * <pre>
     *     weightedAverage = (Σ (score * weight)) / Σ weight
     * </pre>
     *
     * Donde:
     * - `score` es la puntuación dada por los huéspedes.
     * - `weight` es el peso que tiene el score.
     *
     * Este método suma los productos de cada puntuación por su peso (numerador) y los divide
     * por la suma total de pesos (denominador).
     *
     * @param hotelName nombre del hotel
     * @param projectionList lista de proyecciones con score y weight para ese hotel
     * @return un DTO con el hotel y su promedio ponderado
     */
    private WeightedKpiResult calculateWeightedAverage(String hotelName, List<SurveyScoreGroupProjection> projectionList) {
        double numerator = projectionList.stream()
                .mapToDouble(SurveyScoreGroupProjection::weightedScore)
                .sum();

        double denominator = projectionList.stream()
                .map(row -> Optional.ofNullable(row.getWeight()).orElse(SurveyScoreGroupProjection.DEFAULT_VALUE))
                .mapToDouble(Double::doubleValue)
                .sum();


        double weightedAvg = denominator == 0 ? 0.0 : numerator / denominator;

        return new WeightedKpiResult(hotelName, weightedAvg);
    }
}
