package com.myhotel.template.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DomainStatsResult<T, S>(
        @JsonProperty("domain") T domain,
        @JsonProperty("count") S count
) {

    public DomainStatsResult {
        if (domain == null) {
            throw new IllegalArgumentException("Domain cannot be null");
        }
        if (count == null) {
            throw new IllegalArgumentException("domainCount cannot be null");
        }
    }

}