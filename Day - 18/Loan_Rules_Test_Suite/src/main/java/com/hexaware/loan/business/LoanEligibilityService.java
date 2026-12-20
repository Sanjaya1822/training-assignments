package com.hexaware.loan.business;

import com.hexaware.loan.model.Applicant;

/**
 * Day 11 loan rules under test.
 *
 * The Day 11 handout specifies the rule categories and age range, but does not
 * publish numeric thresholds for EMI ratio, credit bands, accepted employment
 * types, or existing-loan count. Those values are isolated below as explicit
 * assumptions so they can be replaced with the trainer's exact Day 11 values.
 */
public class LoanEligibilityService {
    public static final double MAX_EMI_TO_INCOME_RATIO = 0.50;
    public static final int MINIMUM_CREDIT_SCORE = 650;
    public static final int MAXIMUM_CREDIT_SCORE = 900;
    public static final int MAX_EXISTING_LOANS = 2;

    public boolean isAgeEligible(int age) {
        return age >= 21 && age <= 60;
    }

    public boolean isIncomeToEmiRatioEligible(double monthlyIncome, double monthlyEmi) {
        if (!Double.isFinite(monthlyIncome) || !Double.isFinite(monthlyEmi)
                || monthlyIncome <= 0 || monthlyEmi < 0) return false;
        return monthlyEmi / monthlyIncome <= MAX_EMI_TO_INCOME_RATIO;
    }

    public boolean isCreditScoreEligible(int score) {
        return score >= MINIMUM_CREDIT_SCORE && score <= MAXIMUM_CREDIT_SCORE;
    }

    public String getCreditBand(int score) {
        if (score < 300 || score > 900) throw new IllegalArgumentException("Credit score must be between 300 and 900");
        if (score >= 750) return "EXCELLENT";
        if (score >= 700) return "GOOD";
        if (score >= 650) return "FAIR";
        return "POOR";
    }

    public boolean isEmploymentTypeEligible(String employmentType) {
        if (employmentType == null) return false;
        return employmentType.equalsIgnoreCase("SALARIED")
                || employmentType.equalsIgnoreCase("SELF-EMPLOYED");
    }

    public boolean isExistingLoanLimitEligible(int existingLoanCount) {
        return existingLoanCount >= 0 && existingLoanCount <= MAX_EXISTING_LOANS;
    }

    /** Final decision: all five input checks must pass. */
    public boolean isEligible(Applicant applicant) {
        validateApplicant(applicant);
        return isAgeEligible(applicant.getAge())
                && isIncomeToEmiRatioEligible(applicant.getMonthlyIncome(), applicant.getMonthlyEmi())
                && isCreditScoreEligible(applicant.getCreditScore())
                && isEmploymentTypeEligible(applicant.getEmploymentType())
                && isExistingLoanLimitEligible(applicant.getExistingLoanCount());
    }

    private void validateApplicant(Applicant applicant) {
        if (applicant == null) throw new IllegalArgumentException("Applicant must not be null");
        if (applicant.getName() == null || applicant.getName().isBlank())
            throw new IllegalArgumentException("Applicant name is required");
        if (applicant.getAge() < 0) throw new IllegalArgumentException("Age cannot be negative");
        if (!Double.isFinite(applicant.getMonthlyIncome()) || applicant.getMonthlyIncome() < 0)
            throw new IllegalArgumentException("Monthly income must be finite and non-negative");
        if (!Double.isFinite(applicant.getMonthlyEmi()) || applicant.getMonthlyEmi() < 0)
            throw new IllegalArgumentException("Monthly EMI must be finite and non-negative");
        if (applicant.getCreditScore() < 300 || applicant.getCreditScore() > 900)
            throw new IllegalArgumentException("Credit score must be between 300 and 900");
        if (applicant.getExistingLoanCount() < 0)
            throw new IllegalArgumentException("Existing loan count cannot be negative");
    }
}
