package org.example.ats.entity;

import jakarta.persistence.*;
import org.example.ats.DocumentsStatus;
import org.example.ats.OnboardingStatus;

import java.time.LocalDate;

@Entity
@Table(name = "onboarding")
public class Onboarding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    private OnboardingStatus onboardingStatus;

    @Enumerated(EnumType.STRING)
    private DocumentsStatus documentsStatus;
    @OneToOne
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }

    public DocumentsStatus getDocumentsStatus() { return documentsStatus; }
    public void setDocumentsStatus(DocumentsStatus documentsStatus) { this.documentsStatus = documentsStatus; }

    public OnboardingStatus getOnboardingStatus() { return onboardingStatus; }
    public void setOnboardingStatus(OnboardingStatus onboardingStatus) { this.onboardingStatus = onboardingStatus; }

    public Candidate getCandidate() { return candidate; }
    public void setCandidate(Candidate candidate) { this.candidate = candidate; }
}
