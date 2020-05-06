package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

public class BalanceModel {
    private final SimpleObjectProperty<BigDecimal> balanceId;
    private final SimpleObjectProperty<BigDecimal> balanceType;
    private final SimpleObjectProperty<BigDecimal> balance;

    public BalanceModel(SimpleObjectProperty<BigDecimal> balanceId, SimpleObjectProperty<BigDecimal> balanceType, SimpleObjectProperty<BigDecimal> balance) {
        this.balanceId = balanceId;
        this.balanceType = balanceType;
        this.balance = balance;
    }

    public BigDecimal getBalanceId() {
        return balanceId.get();
    }

    public SimpleObjectProperty<BigDecimal> balanceIdProperty() {
        return balanceId;
    }

    public BigDecimal getBalanceType() {
        return balanceType.get();
    }

    public SimpleObjectProperty<BigDecimal> balanceTypeProperty() {
        return balanceType;
    }

    public BigDecimal getBalance() {
        return balance.get();
    }

    public SimpleObjectProperty<BigDecimal> balanceProperty() {
        return balance;
    }

    /**
     * Add an amount to current balance.
     *
     * @param amount amount to add
     */
    public void addBalance(BigDecimal amount) {
        getBalance().add(amount);
    }

}
