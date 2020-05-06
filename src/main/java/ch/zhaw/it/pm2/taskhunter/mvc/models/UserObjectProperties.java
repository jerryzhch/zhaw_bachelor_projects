package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleObjectProperty;

import java.math.BigDecimal;

/**
 * UserObjectProperties to bundle all the SimpleObjectProperty types for user information.
 * @author: Tirabassi, Luca (tirabluc)
 */
public class UserObjectProperties {

    private final SimpleObjectProperty<BigDecimal> userId;
    private final SimpleObjectProperty<BigDecimal> experiencePoints;
    private final SimpleObjectProperty<WalletModel> wallet;
    private final SimpleObjectProperty<AddressModel> address;

    public UserObjectProperties(SimpleObjectProperty<BigDecimal> userId, SimpleObjectProperty<BigDecimal> experiencePoints, SimpleObjectProperty<WalletModel> wallet, SimpleObjectProperty<AddressModel> address) {
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.wallet = wallet;
        this.address = address;
    }

    public UserObjectProperties(BigDecimal userId, BigDecimal experiencePoints, WalletModel wallet, AddressModel address){
        this.userId = new SimpleObjectProperty<>(userId);
        this.experiencePoints = new SimpleObjectProperty<>(experiencePoints);
        this.wallet = new SimpleObjectProperty<>(wallet);
        this.address = new SimpleObjectProperty<>(address);
    }

    public UserObjectProperties(UserObjectCriteria userObjectCriteria){
        this.userId = new SimpleObjectProperty<>(userObjectCriteria.getUserId());
        this.experiencePoints = new SimpleObjectProperty<>(userObjectCriteria.getExperiencePoints());
        this.wallet = new SimpleObjectProperty<>(userObjectCriteria.getWallet());
        this.address = new SimpleObjectProperty<>(userObjectCriteria.getAddress());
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

    public AddressModel getAddress() {
        return address.get();
    }

    /*
    * The properties.
    * */
    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return experiencePoints;
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
    }

    public SimpleObjectProperty<AddressModel> addressProperty() {
        return address;
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userId;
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

    public void setAddress(AddressModel address) {
        this.address.set(address);
    }

    /**
     * Adds experience points.
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.experiencePoints.set(this.experiencePoints.get().add(experience));
    }
}
