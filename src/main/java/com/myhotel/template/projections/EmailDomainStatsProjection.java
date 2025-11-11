package com.myhotel.template.projections;

public interface EmailDomainStatsProjection {
    String getDomain();
    Integer getCount();
}