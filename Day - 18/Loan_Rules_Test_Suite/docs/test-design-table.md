# Test-design table – Day 18 Set 1

The Day 11 assignment (page 2) names six rules: age band (21–60), income-to-EMI ratio, credit-score band, employment type, existing-loan limit and final decision.

**Important threshold note:** The Day 11 handout does not specify numeric thresholds for the EMI ratio, credit bands, accepted employment types or maximum existing-loan count. This implementation uses explicit sample assumptions in `LoanEligibilityService`; replace them if your trainer gave exact values elsewhere.

| Rule | Positive | Negative | Boundary | Edge / invalid |
|---|---|---|---|---|
| Age band 21–60 | Age 30 | 20, 61 | 21 and 60 | Negative age throws during applicant validation |
| Income-to-EMI ratio | EMI is 30% of income | EMI is above 50% | Exactly 50% | Zero income, negative EMI, NaN/infinity |
| Credit-score band | 650–900 | Below 650 | 650 and 900 | Below 300 or above 900 throws for applicant input |
| Employment type | Salaried, self-employed | Contract, unemployed | Case-insensitive accepted values | Null employment type |
| Existing-loan limit | 0–2 existing loans | More than 2 | 0 and 2 | Negative count |
| Final decision | All five checks pass | Any one check fails | Applicant exactly on rule boundaries | Null applicant, zero income, invalid score |

## Working assumptions in this sample
- EMI-to-monthly-income ratio must be <= 50%.
- Credit score eligibility is 650–900; score bands: Poor <650, Fair 650–699, Good 700–749, Excellent >=750.
- Accepted employment types: Salaried and Self-employed.
- Maximum existing loans: 2.
- The final decision approves only when all five preceding checks pass.

## Coverage explanation
JaCoCo measures executed code lines/branches. Above 90% coverage does not prove the business rules are correct, that every meaningful scenario was considered, or that assertions are strong enough. Requirements must still be checked against the Day 11 specification.
