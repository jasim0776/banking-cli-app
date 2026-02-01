package model;

import java.math.BigDecimal;

public class User {

    private String name;
    private BigDecimal cash;
    private SavingsAccount savingsAccount;
    private InvestmentAccount investmentAccount;

    public User(String name) {
        this.name = name;
        this.cash = new BigDecimal("1000");
        this.savingsAccount = new SavingsAccount();
        this.investmentAccount = new InvestmentAccount();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getCash() {
        return cash;
    }

    public void addCash(BigDecimal amount) {
        cash = cash.add(amount);
    }

    public void subtractCash(BigDecimal amount) {
        cash = cash.subtract(amount);
    }

    public SavingsAccount getSavingsAccount() {
        return savingsAccount;
    }

    public InvestmentAccount getInvestmentAccount() {
        return investmentAccount;
    }
}
