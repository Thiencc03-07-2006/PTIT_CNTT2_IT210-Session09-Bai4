package com.local.bai4.controller;

import com.local.bai4.model.dto.SellerForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("sellerForm")
public class SellerController {

    @ModelAttribute("sellerForm")
    public SellerForm initForm() {
        return new SellerForm();
    }

    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/register/step2";
    }

    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/register/step3";
    }

    @GetMapping("/step3")
    public String step3(@ModelAttribute("sellerForm") SellerForm form, Model model) {
        model.addAttribute("data", form);
        return "step3";
    }

    @PostMapping("/complete")
    public String complete(@ModelAttribute("sellerForm") SellerForm form, SessionStatus sessionStatus) {
        System.out.println("SAVE DB: " + form.getFullName() + " - " + form.getShopName());
        sessionStatus.setComplete();
        return "redirect:/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}