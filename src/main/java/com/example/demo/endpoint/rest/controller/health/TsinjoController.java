package com.example.demo.endpoint.rest.controller.health;

import com.example.demo.model.DonationForm;
import com.example.demo.service.DonationService;
import com.example.demo.service.HelpService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@ComponentScan(basePackages = "com.example.demo")
@RequestMapping("api")
public class TsinjoController {

    private final DonationService donationService;
    private final HelpService helpService;

    @GetMapping("/")
    public String index(Model model) {
        System.out.println("Tentative d'accès à l'index");
        model.addAttribute("donations", donationService.getAllDonationsOrderByDateDesc());
        model.addAttribute("helps", helpService.getAllHelpsOrderByDateDesc());
        model.addAttribute("donationForm", new DonationForm());
        return "index";
    }

    @PostMapping("/donations")
    public String submitDonation(@ModelAttribute DonationForm form,
                                 RedirectAttributes redirectAttributes) {
        try {
            donationService.createDonation(form);
            redirectAttributes.addFlashAttribute("success",
                    "Don de " + form.getAmount() + " Ar soumis avec succès ! Vérification en cours...");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Erreur lors de la soumission : " + e.getMessage());
        }
        return "redirect:/";
    }
}