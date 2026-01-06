package org.example.ats.entity;

import jakarta.persistence.*;
import org.example.ats.CandidateStatus;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String resumeUrl;

    @Enumerated(EnumType.STRING)
    private CandidateStatus status;

    // Many candidates can apply for one job
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }

    public CandidateStatus getStatus() { return status; }
    public void setStatus(CandidateStatus status) { this.status = status; }

    public Job getJob() { return job; }
    public void setJob(Job job) { this.job = job; }
}
