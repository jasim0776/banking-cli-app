package model;

import exception.InvalidAmountException;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

public class InvestmentAccount extends Account {

    private Map<Fund, BigDecimal> investments;

    public InvestmentAccount() {
        super();
        investments = new EnumMap<>(Fund.class);

        for (Fund fund : Fund.values()) {
            investments.put(fund, BigDecimal.ZERO);
        }
    }

    public void invest(Fund fund, BigDecimal amount) throws InvalidAmountException {
        withdraw(amount);

        BigDecimal currentAmount = investments.get(fund);
        investments.put(fund, currentAmount.add(amount));
    }

    public void applyGrowth() {
        for (Fund fund : investments.keySet()) {
            BigDecimal current = investments.get(fund);
            BigDecimal growth = current.multiply(fund.getGrowthRate());
            investments.put(fund, current.add(growth));
        }
    }

    public BigDecimal withdrawAllInvestments() {
        BigDecimal total = BigDecimal.ZERO;

        for (Fund fund : investments.keySet()) {
            total = total.add(investments.get(fund));
            investments.put(fund, BigDecimal.ZERO);
        }

        balance = balance.add(total);
        return total;
    }
}
