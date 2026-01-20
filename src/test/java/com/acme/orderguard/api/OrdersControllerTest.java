package com.acme.orderguard.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class OrdersControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void missingClientIdHeader_returns400_errorEnvelope() throws Exception {
        mvc.perform(post("/orders/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-ACME-Correlation-Id", "demo-123")
                        .content(validBody(100)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.traceId").value("demo-123"))
                .andExpect(jsonPath("$.error.code").isNotEmpty())
                .andExpect(jsonPath("$.error.message").isNotEmpty());
    }

    @Test
    void unsupportedCurrency_returns422_errorEnvelope() throws Exception {
        mvc.perform(post("/orders/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-ACME-Correlation-Id", "demo-124")
                        .header("X-ACME-Client-Id", "client-xyz")
                        .content(validBodyWithCurrency(100, "EUR")))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.traceId").value("demo-124"))
                .andExpect(jsonPath("$.error.code").isNotEmpty());
    }

    @Test
    void validHighAmount_returns200_decisionAndRisk() throws Exception {
        mvc.perform(post("/orders/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-ACME-Correlation-Id", "demo-125")
                        .header("X-ACME-Client-Id", "client-xyz")
                        .content(validBody(12000)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.traceId").value("demo-125"))
                .andExpect(jsonPath("$.decision").isNotEmpty())
                .andExpect(jsonPath("$.risk").isNotEmpty())
                .andExpect(jsonPath("$.reasons").isArray());
    }

    private static String validBody(int amount) {
        return validBodyWithCurrency(amount, "USD");
    }

    private static String validBodyWithCurrency(int amount, String currency) {
        return "{"
                + "\"orderId\":\"ord-001\","
                + "\"amount\":" + amount + ","
                + "\"currency\":\"" + currency + "\","
                + "\"customerTier\":\"GOLD\","
                + "\"items\":[{\"sku\":\"sku-1\",\"qty\":1}]"
                + "}";
    }
}
