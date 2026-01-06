package org.example.ats.service;

import org.example.ats.CandidateStatus;
import org.example.ats.DocumentsStatus;
import org.example.ats.OnboardingStatus;
import org.example.ats.entity.Candidate;
import org.example.ats.entity.Onboarding;
import org.example.ats.exception.ResourceNotFoundException;
import org.example.ats.repository.CandidateRepository;
import org.example.ats.repository.OnboardingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class OnboardingService {

    private final OnboardingRepository onboardingRepository;
    private final CandidateRepository candidateRepository;

    public OnboardingService(OnboardingRepository onboardingRepository,
                             CandidateRepository candidateRepository) {
        this.onboardingRepository = onboardingRepository;
        this.candidateRepository = candidateRepository;
    }

    public Onboarding startOnboarding(Long candidateId) {

        // Check candidate exists
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));

        // Check onboarding already exists
        Optional<Onboarding> existing = onboardingRepository.findByCandidateId(candidateId);
        if (existing.isPresent()) {
            throw new IllegalStateException("Onboarding already started for this candidate");
        }


        Onboarding onboarding = new Onboarding();
        onboarding.setCandidate(candidate);
        onboarding.setOnboardingStatus(OnboardingStatus.STARTED);



        onboarding.setDocumentsStatus(DocumentsStatus.PENDING);
        onboarding.setJoiningDate(LocalDate.now().plusDays(15));

        return onboardingRepository.save(onboarding);
    }


}
