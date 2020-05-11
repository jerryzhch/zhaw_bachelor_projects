package ch.zhaw.it.pm2.taskhunter.mvc.models.balances;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

/**
 * Balance BalanceModel class representing the balance model.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class BalanceModel {
    private final SimpleObjectProperty<BigDecimal> balanceId;
    private final SimpleObjectProperty<BalanceType> balanceType;
    private final SimpleObjectProperty<BigDecimal> balance;

    public BalanceModel(SimpleObjectProperty<BigDecimal> balanceId, SimpleObjectProperty<BalanceType> balanceType, SimpleObjectProperty<BigDecimal> balance) {
        this.balanceId = balanceId;
        this.balanceType = balanceType;
        this.balance = balance;
    }

    public BalanceModel(BigDecimal balanceId, BalanceType balanceType, BigDecimal balance){
        this.balanceId = new SimpleObjectProperty<>(balanceId);
        this.balanceType = new SimpleObjectProperty<>(balanceType);
        this.balance = new SimpleObjectProperty<>(balance);
    }

    /*
    * The getter methods.
    * */

    public BigDecimal getBalanceId() {
        return balanceId.get();
    }

    public BalanceType getBalanceType() {
        return balanceType.get();
    }

    public BigDecimal getBalance() {
        return balance.get();
    }

    public SimpleObjectProperty<BalanceType> balanceTypeProperty() {
        return balanceType;
    }

    public SimpleObjectProperty<BigDecimal> balanceProperty() {
        return balance;
    }

    public SimpleObjectProperty<BigDecimal> balanceIdProperty() {
        return balanceId;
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
