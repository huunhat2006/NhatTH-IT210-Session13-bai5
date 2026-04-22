package com.restaurant.it210session13bai5.controller;

import com.restaurant.it210session13bai5.entity.Prescription;
import com.restaurant.it210session13bai5.service.PrescriptionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "form";
    }

    @PostMapping
    public String save(@ModelAttribute Prescription p) {

        p.getDetails().forEach(d -> {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng không được âm");
            }
        });

        service.save(p);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam String code, Model model) {
        model.addAttribute("list", service.search(code));
        return "list";
    }
}