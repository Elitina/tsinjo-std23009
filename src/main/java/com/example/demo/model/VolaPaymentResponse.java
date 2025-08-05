package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VolaPaymentResponse {
    private String id;
    private String status;
    private BigDecimal amount;
    private String method;
    private LocalDateTime createdAt;
}
