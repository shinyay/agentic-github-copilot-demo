package com.acme.orderguard.api.dto;

import java.util.List;

public class OrderValidationResponse {
    private String traceId;
    private String decision;
    private String risk;
    private List<String> reasons;

    public static OrderValidationResponse of(String traceId, String decision, String risk, List<String> reasons) {
        OrderValidationResponse r = new OrderValidationResponse();
        r.traceId = traceId;
        r.decision = decision;
        r.risk = risk;
        r.reasons = reasons;
        return r;
    }

    public String getTraceId() { return traceId; }
    public void setTraceId(String traceId) { this.traceId = traceId; }

    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }

    public String getRisk() { return risk; }
    public void setRisk(String risk) { this.risk = risk; }

    public List<String> getReasons() { return reasons; }
    public void setReasons(List<String> reasons) { this.reasons = reasons; }
}
