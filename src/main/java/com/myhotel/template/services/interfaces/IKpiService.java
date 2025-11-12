package com.myhotel.template.services.interfaces;

import com.myhotel.template.models.DomainStatsResult;
import com.myhotel.template.models.WeightedKpiResult;

import java.util.List;

public interface IKpiService {
    List<DomainStatsResult> getEmailDomainStats();

    List<WeightedKpiResult> getWeightedAverageScore();
}
