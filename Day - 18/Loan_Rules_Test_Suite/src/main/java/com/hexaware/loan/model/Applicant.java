package com.hexaware.loan.model;

/** Applicant data required by the Day 11 Loan Eligibility Engine. */
public class Applicant {
    private final String name;
    private final int age;
    private final double monthlyIncome;
    private final double monthlyEmi;
    private final int creditScore;
    private final String employmentType;
    private final int existingLoanCount;

    public Applicant(String name, int age, double monthlyIncome, double monthlyEmi,
                     int creditScore, String employmentType, int existingLoanCount) {
        this.name = name;
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.monthlyEmi = monthlyEmi;
        this.creditScore = creditScore;
        this.employmentType = employmentType;
        this.existingLoanCount = existingLoanCount;
    }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public double getMonthlyEmi() { return monthlyEmi; }
    public int getCreditScore() { return creditScore; }
    public String getEmploymentType() { return employmentType; }
    public int getExistingLoanCount() { return existingLoanCount; }
}
