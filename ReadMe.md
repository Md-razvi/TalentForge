# TalentForge

### AI-Powered Recruitment & Interview Management Platform

TalentForge is a **Spring Boot-based recruitment platform** designed to simplify the hiring process by connecting recruiters and candidates through a structured recruitment workflow.

The platform allows recruiters to create and publish job openings, while candidates can browse available jobs and apply for positions. As part of the application process, candidates complete an **AI-powered assessment** that evaluates their technical responses and generates a score.

The AI evaluation helps recruiters identify promising candidates who can then be contacted for the next stage of the recruitment process — a personal interview.

---

## Core Idea

TalentForge combines a traditional recruitment workflow with AI-assisted candidate screening.

```text
                         TALENTFORGE
                              │
              ┌───────────────┴───────────────┐
              │                               │
          RECRUITER                        CANDIDATE
              │                               │
              ▼                               ▼
         Create Job                       View Jobs
              │                               │
              ▼                               ▼
        Publish Job  ◄──────────────────── Apply
              │
              ▼
        Applications
              │
              ▼
        AI Assessment
              │
              ▼
        AI Evaluation
              │
              ▼
       Candidate Score
              │
              ▼
      Recruiter Review
              │
              ▼
          Interview
```

The AI score is used as an **initial screening mechanism** to assist recruiters. The final decision to proceed with a candidate remains with the recruiter.

---

# Features

## Authentication & Security

TalentForge provides secure authentication and authorization for users.

* User Registration
* User Login
* JWT-based Authentication
* Role-Based Authorization
* Secure REST APIs
* Password Encryption using BCrypt

---

## Recruiter Module



