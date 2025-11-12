package com.myhotel.template.projections;

public interface EmailDomainStatsProjection {
    String getDomain();
    Long getCount();
}