package Domain.Model;

import java.util.UUID;
import java.util.Random;

public class Company {
    private final UUID companyId;
    private String name;
    private double availableBudget;
    private double debt = 0;
    private double interestRate;
    private double baseReputation;

    private double debtApprovalProbability = 0.7;

    private static final Random random = new Random();

    public Company(String name, double availableBudget, double debt, double debtApprovalProbability, double baseReputation) {
        this.companyId = UUID.randomUUID();
        this.name = name;
        this.availableBudget = availableBudget;
        this.debt = debt;
        this.debtApprovalProbability = debtApprovalProbability;
        this.baseReputation = baseReputation;
    }

    public Company(UUID id, String name, double availableBudget, double debt, double baseReputation) {
        this.companyId = id;
        this.name = name;
        this.availableBudget = availableBudget;
        this.debt = debt;
        this.baseReputation = baseReputation;
    }

    public UUID getCompanyId() {
        return companyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAvailableBudget() {
        return availableBudget;
    }

    public void setAvailableBudget(double availableBudget) {
        this.availableBudget = availableBudget;
    }

    public double getDebt() {
        return debt;
    }

    public void setDebt(double debt) {
        this.debt = debt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getBaseReputation() {
        return baseReputation;
    }

    public void setBaseReputation(double baseReputation) {
        this.baseReputation = baseReputation;
    }

    public boolean takeDebt(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Debt amount cannot be zero or negative");
        }

        if (random.nextDouble() > this.debtApprovalProbability) {
            System.out.println("Debt not approved!");
            return false;
        }

        this.availableBudget += amount;
        this.debt += amount;
        System.out.println("Took debt amount: " + String.valueOf(amount) + "; Commission rate: " + String.valueOf(this.interestRate));
        return true;
    }

    public void updateDebt() {
        this.debt += this.debt * this.interestRate;
    }

    private void normalizeValues() {
        this.availableBudget = Math.max(0, this.availableBudget);
    }

}
