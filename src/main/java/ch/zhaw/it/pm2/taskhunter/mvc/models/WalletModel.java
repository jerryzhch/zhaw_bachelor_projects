package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * Author: Luca Tirabassi (tirabluc)
 * WalletModel and wallet class Object representing the user's wallet.
 */
public class WalletModel {
    private final SimpleObjectProperty<BigDecimal> walletId;
    private final SimpleListProperty<BalanceModel> balances;

    public WalletModel(SimpleObjectProperty<BigDecimal> walletId, SimpleListProperty<BalanceModel> balances) {
        this.walletId = walletId;
        this.balances = balances;
    }

    public BigDecimal getWalletId() {
        return walletId.get();
    }

    public SimpleObjectProperty<BigDecimal> walletIdProperty() {
        return walletId;
    }

    public ObservableList<BalanceModel> getBalances() {
        return balances.get();
    }

    public SimpleListProperty<BalanceModel> balancesProperty() {
        return balances;
    }
}
