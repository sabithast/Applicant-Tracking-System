package org.example.ats.service;

import org.example.ats.entity.Candidate;
import org.example.ats.entity.Interview;
import org.example.ats.repository.CandidateRepository;
import org.example.ats.repository.InterviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final CandidateRepository candidateRepository;

    public InterviewService(InterviewRepository interviewRepository,
                            CandidateRepository candidateRepository) {
        this.interviewRepository = interviewRepository;
        this.candidateRepository = candidateRepository;
    }

    public Interview scheduleInterview(Long candidateId, Interview interview) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        interview.setCandidate(candidate);
        interview.setStatus("SCHEDULED");

        return interviewRepository.save(interview);
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }
}
