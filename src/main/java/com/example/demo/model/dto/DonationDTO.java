package com.example.demo.model.dto;

import com.example.demo.model.Donation;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class DonationDTO {
    private String id;
    private String donorEmail;
    private String donorFullName;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDateTime createdAt;

    public static DonationDTO fromEntity(Donation donation) {
        return DonationDTO.builder()
                .id(String.valueOf(donation.getId()))
                .donorEmail(donation.getDonor().getEmail())
                .donorFullName(donation.getDonor().getFullName())
                .amount(donation.getPayment().getAmount())
                .paymentDate(donation.getPayment().getDate())
                .paymentMethod(donation.getPayment().getMethod())
                .paymentStatus(donation.getPayment().getStatus().name())
                .createdAt(donation.getCreatedAt())
                .build();
    }
}
