package com.hydrorain.guard.controller;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import com.hydrorain.guard.dto.AssessmentForm;
import com.hydrorain.guard.service.RainwaterCalculationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class AssessmentController {

    private final RainwaterCalculationService calculationService;

    public AssessmentController(RainwaterCalculationService calculationService) {
        this.calculationService = calculationService;
    }

    @GetMapping("/assessment")
    public String showAssessmentForm(Model model) {
        model.addAttribute("assessmentForm", new AssessmentForm());
        return "assessment";
    }

    @PostMapping("/assessment")
    public String submitAssessment(
            @Valid @ModelAttribute("assessmentForm")
            AssessmentForm assessmentForm,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "assessment";
        }

        var result = calculationService.calculate(assessmentForm);

        model.addAttribute("submittedForm", assessmentForm);
        model.addAttribute("calculationResult", result);

        return "assessment-result";
    }
}