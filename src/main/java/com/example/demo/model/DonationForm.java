package com.example.demo.model;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class DonationForm {
    private String donorEmail;
    private String donorFullName;
    private BigDecimal amount;
    private String paymentMethod;
    private String paymentId;
}