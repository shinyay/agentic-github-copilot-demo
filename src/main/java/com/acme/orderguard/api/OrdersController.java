package com.acme.orderguard.api;

import com.acme.orderguard.api.dto.ErrorEnvelope;
import com.acme.orderguard.api.dto.OrderValidationRequest;
import com.acme.orderguard.api.dto.OrderValidationResponse;
import com.acme.orderguard.service.OrderValidationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@Validated
public class OrdersController {

    private static final Logger log = LoggerFactory.getLogger(OrdersController.class);

    private final OrderValidationService service;

    public OrdersController(OrderValidationService service) {
        this.service = service;
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(
            @RequestHeader(value = "X-ACME-Correlation-Id", required = false) String correlationId,
            @RequestHeader(value = "X-ACME-Client-Id", required = false) String clientId,
            @Valid @RequestBody(required = false) OrderValidationRequest body
    ) {
        // TODO: Implement according to docs/orderguard-policy.md
        // Baseline behavior: not implemented (intentionally).
        ErrorEnvelope err = ErrorEnvelope.simple(correlationId, "ACME-ORD-VAL-000", "Not implemented");
        log.info("{\"ts\":\"{}\",\"service\":\"orderguard\",\"event\":\"order.validation\",\"correlationId\":\"{}\",\"clientId\":\"{}\",\"errorCode\":\"{}\"}",
                java.time.OffsetDateTime.now(), correlationId, clientId, err.getError().getCode());
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(err);
    }
}
