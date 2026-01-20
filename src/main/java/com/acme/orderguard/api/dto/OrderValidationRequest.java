package com.acme.orderguard.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public class OrderValidationRequest {

    @NotBlank
    private String orderId;

    @NotNull
    @Positive
    private Integer amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String customerTier;

    @NotNull
    @Size(min = 1)
    private List<@Valid OrderItem> items;

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getCustomerTier() { return customerTier; }
    public void setCustomerTier(String customerTier) { this.customerTier = customerTier; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}
