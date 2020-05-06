package ch.zhaw.it.pm2.taskhunter.mvc.models;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author: Tirabassi, Luca (tirabluc)
 * WalletModel and wallet class Object representing the user's wallet.
 */
public class WalletModel {
    private final SimpleObjectProperty<BigDecimal> walletId;
    private final SimpleListProperty<BalanceModel> balances;

    public WalletModel(SimpleObjectProperty<BigDecimal> walletId, SimpleListProperty<BalanceModel> balances) {
        this.walletId = walletId;
        this.balances = balances;
    }

    public WalletModel(BigDecimal walletId, List<BalanceModel> balances){
        this.walletId = new SimpleObjectProperty<>(walletId);
        this.balances = new SimpleListProperty<BalanceModel>();
        this.walletId.set(walletId);
        this.balances.setAll(balances);
    }

    /*
    * The getter methods.
    * */
    public BigDecimal getWalletId() {
        return walletId.get();
    }

    public ObservableList<BalanceModel> getBalances() {
        return balances.get();
    }

    /*
    * The properties.
    * */
    public SimpleObjectProperty<BigDecimal> walletIdProperty() {
        return walletId;
    }

    public SimpleListProperty<BalanceModel> balancesProperty() {
        return balances;
    }

    /*
    * The setter methods.
    * */
    public void setWalletId(BigDecimal walletId) {
        this.walletId.set(walletId);
    }

    public void setBalances(ObservableList<BalanceModel> balances) {
        this.balances.set(balances);
    }

    public static void main(String[] args){
        List<BalanceModel> list = new ArrayList<BalanceModel>();
        list.add(new BalanceModel(BigDecimal.ONE, BalanceType.CASH, new BigDecimal(250.4)));
        WalletModel model = new WalletModel(BigDecimal.ONE, list);
    }


}
