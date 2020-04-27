package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

/**
 * Author: Luca Tirabassi (tirabluc)
 * WalletModel and wallet class Object representing the user's wallet.
 */
public class WalletModel {
    private final SimpleObjectProperty<BigDecimal> walletId;
    private final SimpleObjectProperty<BigDecimal> balance;

    public WalletModel(SimpleObjectProperty<BigDecimal> walletId, SimpleObjectProperty<BigDecimal> balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance.get();
    }

    public SimpleObjectProperty<BigDecimal> balanceProperty() {
        return balance;
    }

    public BigDecimal getWalletId() {
        return walletId.get();
    }

    public SimpleObjectProperty<BigDecimal> walletIdProperty() {
        return walletId;
    }

    /**
     * Add amount to current balance.
     *
     * @param amount amount to be added
     */
    public void addAmount(BigDecimal amount) {
        balance.get().add(amount);
    }
}
