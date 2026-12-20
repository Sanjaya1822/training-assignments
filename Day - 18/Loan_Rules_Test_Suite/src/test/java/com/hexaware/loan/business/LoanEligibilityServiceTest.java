package com.hexaware.loan.business;

import com.hexaware.loan.model.Applicant;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class LoanEligibilityServiceTest {
    private LoanEligibilityService service;
    private Applicant validApplicant;

    @BeforeEach
    void setUp() {
        service = new LoanEligibilityService();
        validApplicant = new Applicant("Arun", 30, 60000, 20000, 750, "SALARIED", 1);
    }

    @AfterEach
    void tearDown() {
        service = null;
        validApplicant = null;
    }

    @Test
    @Tag("smoke")
    @DisplayName("Applicant satisfying all six rules is eligible")
    void allRulesPass() { assertTrue(service.isEligible(validApplicant)); }

    @Test
    @Tag("regression")
    @DisplayName("Age lower boundary 21 is eligible")
    void minimumAgeAccepted() { assertTrue(service.isAgeEligible(21)); }

    @Test
    @DisplayName("Age upper boundary 60 is eligible")
    void maximumAgeAccepted() { assertTrue(service.isAgeEligible(60)); }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 20, 61, 75, 100})
    @DisplayName("Age outside 21 to 60 is rejected")
    void ageOutsideBandRejected(int age) { assertFalse(service.isAgeEligible(age)); }

    @ParameterizedTest
    @CsvSource({"60000,30000,true", "60000,0,true", "60000,30001,false", "100000,50000,true", "100000,50001,false"})
    @DisplayName("Income-to-EMI ratio boundary and normal values")
    void emiRatioCases(double income, double emi, boolean expected) {
        assertEquals(expected, service.isIncomeToEmiRatioEligible(income, emi));
    }

    @Test
    @DisplayName("Zero income cannot pass EMI ratio")
    void zeroIncomeRejected() { assertFalse(service.isIncomeToEmiRatioEligible(0, 0)); }

    @Test
    @DisplayName("Negative EMI is rejected")
    void negativeEmiRejected() { assertFalse(service.isIncomeToEmiRatioEligible(50000, -1)); }

    @ParameterizedTest
    @ValueSource(ints = {650, 700, 750, 800, 900})
    @DisplayName("Credit scores within allowed band are eligible")
    void creditScoreEligible(int score) { assertTrue(service.isCreditScoreEligible(score)); }

    @ParameterizedTest
    @ValueSource(ints = {300, 649, 901})
    @DisplayName("Credit scores outside allowed band are not eligible")
    void creditScoreIneligible(int score) { assertFalse(service.isCreditScoreEligible(score)); }

    @ParameterizedTest
    @CsvSource({"650,FAIR", "699,FAIR", "700,GOOD", "749,GOOD", "750,EXCELLENT", "900,EXCELLENT", "649,POOR"})
    @DisplayName("Credit score is mapped to a band")
    void creditBandMapping(int score, String expected) {
        assertEquals(expected, service.getCreditBand(score));
    }

    @Test
    @DisplayName("Out-of-range credit score throws exception")
    void invalidCreditScoreThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.getCreditBand(901));
    }

    @ParameterizedTest
    @CsvSource({"SALARIED,true", "SELF-EMPLOYED,true", "salaried,true", "CONTRACT,false", "UNEMPLOYED,false"})
    @DisplayName("Employment type eligibility")
    void employmentTypeCases(String type, boolean expected) {
        assertEquals(expected, service.isEmploymentTypeEligible(type));
    }

    @Test
    @DisplayName("Null employment type is rejected")
    void nullEmploymentTypeRejected() { assertFalse(service.isEmploymentTypeEligible(null)); }

    @ParameterizedTest
    @CsvSource({"0,true", "1,true", "2,true", "3,false", "-1,false"})
    @DisplayName("Existing loan count limit")
    void existingLoanLimitCases(int count, boolean expected) {
        assertEquals(expected, service.isExistingLoanLimitEligible(count));
    }

    @Test
    @DisplayName("Applicant failing age rule is rejected by final decision")
    void finalDecisionRejectsAgeFailure() {
        Applicant a = new Applicant("Test", 20, 60000, 10000, 750, "SALARIED", 1);
        assertFalse(service.isEligible(a));
    }

    @Test
    @DisplayName("Applicant failing EMI rule is rejected by final decision")
    void finalDecisionRejectsEmiFailure() {
        Applicant a = new Applicant("Test", 30, 60000, 40000, 750, "SALARIED", 1);
        assertFalse(service.isEligible(a));
    }

    @Test
    @DisplayName("Null applicant throws IllegalArgumentException")
    void nullApplicantThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.isEligible(null));
    }

    @Test
    @DisplayName("Negative age throws IllegalArgumentException")
    void negativeAgeThrows() {
        Applicant a = new Applicant("Test", -1, 60000, 10000, 750, "SALARIED", 1);
        assertThrows(IllegalArgumentException.class, () -> service.isEligible(a));
    }

    @Test
    @DisplayName("Zero income applicant is rejected")
    void zeroIncomeApplicantRejected() {
        Applicant a = new Applicant("Test", 30, 0, 0, 750, "SALARIED", 1);
        assertFalse(service.isEligible(a));
    }

    @Test
    @DisplayName("Related eligibility checks are grouped")
    void relatedRulesAssertedTogether() {
        assertAll(
            () -> assertTrue(service.isAgeEligible(validApplicant.getAge())),
            () -> assertTrue(service.isIncomeToEmiRatioEligible(validApplicant.getMonthlyIncome(), validApplicant.getMonthlyEmi())),
            () -> assertTrue(service.isCreditScoreEligible(validApplicant.getCreditScore())),
            () -> assertTrue(service.isEmploymentTypeEligible(validApplicant.getEmploymentType())),
            () -> assertTrue(service.isExistingLoanLimitEligible(validApplicant.getExistingLoanCount()))
        );
    }

    @Test
    @Disabled("Demonstration only: disabled as requested by the Day 18 brief; enable when an external credit-bureau integration exists.")
    @DisplayName("External credit-bureau integration placeholder")
    void externalCreditBureauIntegration() { fail("Intentionally disabled demonstration test"); }
}
