package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

public class UserObjectProperties {

    private final SimpleObjectProperty<BigDecimal> userId;
    private final SimpleObjectProperty<BigDecimal> experiencePoints;
    private final SimpleObjectProperty<WalletModel> wallet;
    private final SimpleObjectProperty<AddressModel> userAddress;

    public UserObjectProperties(SimpleObjectProperty<BigDecimal> userId, SimpleObjectProperty<BigDecimal> experiencePoints, SimpleObjectProperty<WalletModel> wallet, SimpleObjectProperty<AddressModel> userAddress) {
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.wallet = wallet;
        this.userAddress = userAddress;
    }

    /*
    * The getter methods.
    * */

    public BigDecimal getUserId() {
        return userId.get();
    }

    public BigDecimal getExperiencePoints() {
        return experiencePoints.get();
    }

    public WalletModel getWallet() {
        return wallet.get();
    }

    public AddressModel getUserAddress() {
        return userAddress.get();
    }

    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return experiencePoints;
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userId;
    }

    public SimpleObjectProperty<AddressModel> userAddressProperty() {
        return userAddress;
    }

    /*
    * The setter methods.
    * */
    public void setUserId(BigDecimal userId) {
        this.userId.set(userId);
    }

    public void setExperiencePoints(BigDecimal experiencePoints) {
        this.experiencePoints.set(experiencePoints);
    }

    public void setWallet(WalletModel wallet) {
        this.wallet.set(wallet);
    }

    public void setUserAddress(AddressModel userAddress) {
        this.userAddress.set(userAddress);
    }


    /**
     * Adds experience points.
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.experiencePoints.set(this.experiencePoints.get().add(experience));
    }
}
