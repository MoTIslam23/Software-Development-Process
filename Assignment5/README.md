# Assignment 5 - Job Comparison App Design

An object-oriented design for a single-user application that helps job seekers compare offers based on weighted financial metrics.

## Overview

The application allows users to enter their current job details, add job offers, adjust comparison weights, and rank all jobs using a composite scoring formula.

## Design Highlights

- **Job Data Model** - Captures title, company, location (with cost-of-living index), salary, bonus, relocation allowance, wellness fund, and dental insurance
- **Weighted Ranking Formula** - Scores jobs using adjustable weights across five categories:
  ```
  Score = (w1*AdjSalary + w2*AdjBonus + w3*Relocation + w4*Wellness + w5*Dental) / TotalWeights
  ```
  Salary and bonus are adjusted by cost-of-living index for fair comparison
- **Separation of Concerns** - `JobManager` handles state, `ComparisonEngine` handles scoring, `ComparisonResult` wraps ranked output

## Files

```
design-description.md   # Full design specification
design.pdf              # UML class diagram
```

## Key Design Patterns

- Inheritance (`CurrentJob` and `JobOffer` extend `Job`)
- Value object pattern for `Location`
- Engine pattern for stateless scoring logic
- Designed for extensibility (future persistence layer, additional metrics)
