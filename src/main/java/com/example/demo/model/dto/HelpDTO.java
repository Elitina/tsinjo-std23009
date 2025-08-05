package com.example.demo.model.dto;

import com.example.demo.model.Help;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class HelpDTO {
    private String id;
    private String beneficiaryEmail;
    private String beneficiaryFullName;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private String paymentMethod;
    private String accidentDescription;
    private LocalDateTime createdAt;

    public static HelpDTO fromEntity(Help help) {
        return HelpDTO.builder()
                .id(String.valueOf(help.getId()))
                .beneficiaryEmail(help.getBeneficiary().getEmail())
                .beneficiaryFullName(help.getBeneficiary().getFullName())
                .amount(help.getPayment().getAmount())
                .paymentDate(help.getPayment().getDate())
                .paymentMethod(help.getPayment().getMethod())
                .accidentDescription(help.getAccidentDescription())
                .createdAt(help.getCreatedAt())
                .build();
    }
}