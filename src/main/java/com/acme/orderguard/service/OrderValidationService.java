package com.acme.orderguard.service;

import com.acme.orderguard.api.dto.OrderValidationRequest;

import java.util.List;

public class OrderValidationService {

    public record Result(String decision, String risk, List<String> reasons) {}

    public Result validate(OrderValidationRequest req) {
        // TODO: Implement policy-driven validation in later branches.
        return new Result("ALLOW", "LOW", List.of("not-implemented")); 
    }
}
