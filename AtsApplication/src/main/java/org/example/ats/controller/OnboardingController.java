package org.example.ats.controller;

import org.example.ats.entity.Onboarding;
import org.example.ats.service.OnboardingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/onboarding")
public class OnboardingController {

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("/onboard/{candidateId}")
    public ResponseEntity<?> onboard(@PathVariable Long candidateId) {
        try {
            return ResponseEntity.ok(onboardingService.startOnboarding(candidateId));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
