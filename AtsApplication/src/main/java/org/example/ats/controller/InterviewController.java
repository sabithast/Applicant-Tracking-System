package org.example.ats.controller;

import org.example.ats.entity.Interview;
import org.example.ats.service.InterviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/schedule/{candidateId}")
    public Interview scheduleInterview(@PathVariable Long candidateId,
                                       @RequestBody Interview interview) {
        return interviewService.scheduleInterview(candidateId, interview);
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }
}
