package org.example.ats.controller;

import org.example.ats.entity.Candidate;
import org.example.ats.service.CandidateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }


    @PostMapping("/apply/{jobId}")
    public Candidate applyForJob(@PathVariable Long jobId,
                                 @RequestBody Candidate candidate) {
        return candidateService.applyCandidate(jobId, candidate);
    }

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    @PutMapping("/join/{id}")
    public Candidate markAsJoined(@PathVariable Long id) {
        return candidateService.markAsJoined(id);
    }
}
