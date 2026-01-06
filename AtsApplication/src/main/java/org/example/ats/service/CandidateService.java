package org.example.ats.service;

import org.example.ats.CandidateStatus;
import org.example.ats.entity.Candidate;
import org.example.ats.entity.Job;
import org.example.ats.exception.ResourceNotFoundException;
import org.example.ats.repository.CandidateRepository;
import org.example.ats.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;
    private final EmailService emailService;

    public CandidateService(CandidateRepository candidateRepository,
                            JobRepository jobRepository,
                            EmailService emailService) {
        this.candidateRepository = candidateRepository;
        this.jobRepository = jobRepository;
        this.emailService = emailService;
    }

    public Candidate applyCandidate(Long jobId, Candidate candidate) {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        candidate.setJob(job);
        candidate.setStatus(CandidateStatus.APPLIED);


        Candidate savedCandidate = candidateRepository.save(candidate);


        emailService.sendApplicationMail(
                savedCandidate.getEmail(),
                savedCandidate.getName()
        );

        return savedCandidate;
    }

    public Candidate getCandidateById(Long candidateId) {
        return candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
    }

    public Candidate markAsJoined(Long candidateId) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));

        candidate.setStatus(CandidateStatus.JOINED);

        Candidate savedCandidate = candidateRepository.save(candidate);

        //send joined mail
        emailService.sendEmail(
                savedCandidate.getEmail(),
                "Welcome Onboard",
                "Congratulations " + savedCandidate.getName() +
                        ",\n\nYou have successfully joined the company.\n\nATS Team"
        );

        return savedCandidate;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }
}
