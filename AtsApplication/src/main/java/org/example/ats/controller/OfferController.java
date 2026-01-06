package org.example.ats.controller;

import org.example.ats.entity.Offer;
import org.example.ats.service.OfferService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/offers")
public class OfferController {

    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    @PostMapping("/create/{candidateId}")
    public Offer createOffer(@PathVariable Long candidateId,
                             @RequestBody Offer offer) {
        return offerService.createOffer(candidateId, offer);
    }
}
