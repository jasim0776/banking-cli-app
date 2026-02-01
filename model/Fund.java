package model;

import java.math.BigDecimal;

public enum Fund {

    LOW_RISK(new BigDecimal("0.02")),
    MEDIUM_RISK(new BigDecimal("0.05")),
    HIGH_RISK(new BigDecimal("0.10"));

    private BigDecimal growthRate;

    Fund(BigDecimal growthRate) {
        this.growthRate = growthRate;
    }

    public BigDecimal getGrowthRate() {
        return growthRate;
    }
}
