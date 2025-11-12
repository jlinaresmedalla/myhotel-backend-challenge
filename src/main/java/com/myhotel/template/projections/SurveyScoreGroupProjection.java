package com.myhotel.template.projections;

import java.util.Optional;

public interface SurveyScoreGroupProjection {

    double DEFAULT_VALUE = 1D;

    String getHotelName();
    Long getHotelId();
    Double getScore();
    Double getWeight();

    default double weightedScore() {
        double score = Optional.ofNullable(getScore()).orElse(DEFAULT_VALUE);
        double weight = Optional.ofNullable(getWeight()).orElse(DEFAULT_VALUE);
        return score * weight;
    }
}
