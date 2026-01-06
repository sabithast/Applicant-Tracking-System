package org.example.ats.service;

import org.example.ats.entity.Candidate;
import org.example.ats.entity.Offer;
import org.example.ats.repository.CandidateRepository;
import org.example.ats.repository.OfferRepository;
import org.springframework.stereotype.Service;

@Service
public class OfferService {

    private final OfferRepository offerRepository;
    private final CandidateRepository candidateRepository;

    public OfferService(OfferRepository offerRepository,
                        CandidateRepository candidateRepository) {
        this.offerRepository = offerRepository;
        this.candidateRepository = candidateRepository;
    }

    public Offer createOffer(Long candidateId, Offer offer) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        offer.setCandidate(candidate);
        offer.setStatus("OFFERED");

        return offerRepository.save(offer);
    }
}
