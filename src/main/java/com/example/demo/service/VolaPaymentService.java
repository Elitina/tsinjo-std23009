package com.example.demo.service;

import com.example.demo.model.Payment;
import com.example.demo.model.PaymentStatus;
import com.example.demo.model.VolaPaymentResponse;
import com.example.demo.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
public class VolaPaymentService {

    @Value("${vola.api.key}")
    private String apiKey;

    @Value("${vola.api.url}")
    private String volaUrl;

    private final RestTemplate restTemplate;
    private final PaymentRepository paymentRepository;

    public VolaPaymentService() {
        this.restTemplate = new RestTemplate();
        this.paymentRepository = null; // Sera injecté
    }

    public VolaPaymentService(RestTemplate restTemplate, PaymentRepository paymentRepository) {
        this.restTemplate = restTemplate;
        this.paymentRepository = paymentRepository;
    }

    public void submitPaymentVerification(String paymentId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-Key", apiKey);
        headers.set("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            restTemplate.postForObject(
                    volaUrl + "/payments/" + paymentId + "/verify",
                    entity,
                    String.class
            );
            System.out.println("Payment " + paymentId + " submitted to Vola for verification");
        } catch (Exception e) {
            System.err.println("Error submitting payment " + paymentId + " to Vola: " + e.getMessage());
        }
    }

    @Scheduled(fixedDelay = 30000) // 30 secondes
    public void checkPendingPayments() {
        if (paymentRepository == null) return;

        List<Payment> pendingPayments = paymentRepository.findByStatus(PaymentStatus.VERIFYING);
        System.out.println("Checking " + pendingPayments.size() + " pending payments");

        for (Payment payment : pendingPayments) {
            checkPaymentStatus(payment.getId());
        }
    }

    private void checkPaymentStatus(String paymentId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-Key", apiKey);
        headers.set("Content-Type", "application/json");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<VolaPaymentResponse> response = restTemplate.exchange(
                    volaUrl + "/payments/" + paymentId,
                    HttpMethod.GET,
                    entity,
                    VolaPaymentResponse.class
            );

            if (response.getBody() != null && response.getStatusCode().is2xxSuccessful()) {
                PaymentStatus newStatus = PaymentStatus.valueOf(response.getBody().getStatus());
                updatePaymentStatus(paymentId, newStatus);
                System.out.println("Payment " + paymentId + " status updated to " + newStatus);
            }
        } catch (Exception e) {
            System.err.println("Error checking payment " + paymentId + " status: " + e.getMessage());
        }
    }

    private void updatePaymentStatus(String paymentId, PaymentStatus status) {
        if (paymentRepository == null) return;

        Payment payment = paymentRepository.findById(paymentId).orElse(null);
        if (payment != null) {
            payment.setStatus(status);
            paymentRepository.save(payment);
        }
    }
}