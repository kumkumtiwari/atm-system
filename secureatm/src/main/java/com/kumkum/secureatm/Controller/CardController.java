package com.kumkum.secureatm.Controller;

import com.kumkum.secureatm.Repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.kumkum.secureatm.Service.EmailService;


import java.util.Random;

@Controller
public class CardController {
    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private EmailService emailService;

    private int generatedOtp;

    @GetMapping("/card-login")
    public String cardLogin(@RequestParam("cardNumber") String cardNumber, Model model) {
        if (cardRepository.existsById(cardNumber)) {
            //  Generate a 4-digit OTP
            generatedOtp = new Random().nextInt(9000) + 1000;
            System.out.println("Generated OTP: " + generatedOtp); //  Debug log
            String toEmail = "tiwarikumkum439@gmail.com"; // <--  real email
            emailService.sendOtpEmail(toEmail, generatedOtp);


            //  Show OTP verification page
            model.addAttribute("message", "Card verified successfully! OTP sent.");
            return "verifyotp"; //  redirect to OTP input page
        } else {
            model.addAttribute("error", "Invalid cardNumber");
            return "index";
        }
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam("otp") int otp, Model model) {
        if (otp == generatedOtp) {
            model.addAttribute("message", "OTP Verified Successfully!");
            return "dashboard"; //  success ke jagah dashboard pe bhej do
        } else {
            model.addAttribute("error", "Invalid OTP! Please try again.");
            return "verifyotp";
        }
    }

}
