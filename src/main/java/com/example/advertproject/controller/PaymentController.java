package com.example.advertproject.controller;

import com.example.advertproject.model.Payment;
import com.example.advertproject.service.CustomerService;
import com.example.advertproject.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private CustomerService customerService;

    @GetMapping("/payments")
    public String listPayments(Model model) {
        model.addAttribute("payments", paymentService.getAllPayments());
        model.addAttribute("payment", new Payment());
        model.addAttribute("customers", customerService.getAllCustomers());
        return "payments";
    }

    @PostMapping("/payments")
    public String savePayment(@ModelAttribute("payment") Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payments";
    }

    @GetMapping("/payments/new")
    public String newPaymentForm(Model model) {
        model.addAttribute("payment", new Payment());
        model.addAttribute("customers", customerService.getAllCustomers());
        return "new_payment";
    }

    @GetMapping("/payments/edit/{id}")
    public String editPaymentForm(@PathVariable Long id, Model model) {
        model.addAttribute("payment", paymentService.getPaymentById(id));
        model.addAttribute("customers", customerService.getAllCustomers());
        return "edit_payment";
    }

    @PostMapping("/payments/{id}")
    public String updatePayment(@PathVariable Long id, @ModelAttribute("payment") Payment payment) {
        Payment existingPayment = paymentService.getPaymentById(id);
        existingPayment.setId(id);
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setPaymentDate(payment.getPaymentDate());
        existingPayment.setCustomer(payment.getCustomer());
        paymentService.savePayment(existingPayment);
        return "redirect:/payments";
    }

    @GetMapping("/payments/delete/{id}")
    public String deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return "redirect:/payments";
    }
}