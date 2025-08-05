package com.example.demo.service;

import com.example.demo.model.Donation;
import com.example.demo.model.DonationForm;
import com.example.demo.model.Donor;
import com.example.demo.model.Payment;
import com.example.demo.repository.DonationRepository;
import com.example.demo.repository.DonorRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class DonationService {

    private final DonationRepository donationRepository;
    private final DonorRepository donorRepository;
    private final PaymentRepository paymentRepository;
    private final VolaPaymentService volaPaymentService;

    public DonationService(DonationRepository donationRepository,
                           DonorRepository donorRepository,
                           PaymentRepository paymentRepository,
                           VolaPaymentService volaPaymentService) {
        this.donationRepository = donationRepository;
        this.donorRepository = donorRepository;
        this.paymentRepository = paymentRepository;
        this.volaPaymentService = volaPaymentService;
    }

    public void createDonation(DonationForm form) {
        Donor donor = donorRepository.findByEmail(form.getDonorEmail())
                .orElseGet(() -> {
                    Donor newDonor = new Donor(form.getDonorEmail(), form.getDonorFullName());
                    return donorRepository.save(newDonor);
                });

        // Créer le paiement
        Payment payment = new Payment(
                form.getPaymentId(),
                form.getAmount(),
                LocalDateTime.now(),
                form.getPaymentMethod()
        );
        payment = paymentRepository.save(payment);

        // Créer la donation
        Donation donation = new Donation(donor, payment);
        donationRepository.save(donation);

        // Soumettre à Vola pour vérification
        volaPaymentService.submitPaymentVerification(payment.getId());
    }

    @Transactional(readOnly = true)
    public List<Donation> getAllDonationsOrderByDateDesc() {
        return donationRepository.findAllWithDetailsOrderByCreatedAtDesc();
    }
}
