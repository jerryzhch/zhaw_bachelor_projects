package ch.zhaw.it.pm2.taskhunter.mvc.models.users.userproperties;

import ch.zhaw.it.pm2.taskhunter.mvc.models.wallets.WalletModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias.UserObjectCriteria;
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

    public UserObjectProperties(SimpleObjectProperty<BigDecimal> userId, SimpleObjectProperty<BigDecimal> experiencePoints, SimpleObjectProperty<WalletModel> wallet) {
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.wallet = wallet;
    }

    public UserObjectProperties(BigDecimal userId, BigDecimal experiencePoints, WalletModel wallet){
        this.userId = new SimpleObjectProperty<>(userId);
        this.experiencePoints = new SimpleObjectProperty<>(experiencePoints);
        this.wallet = new SimpleObjectProperty<>(wallet);
    }

    public UserObjectProperties(UserObjectCriteria userObjectCriteria){
        this.userId = new SimpleObjectProperty<>(userObjectCriteria.getUserId());
        this.experiencePoints = new SimpleObjectProperty<>(userObjectCriteria.getExperiencePoints());
        this.wallet = new SimpleObjectProperty<>(userObjectCriteria.getWallet());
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

    /*
    * The properties.
    * */
    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return experiencePoints;
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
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

    /**
     * Adds experience points.
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.experiencePoints.set(this.experiencePoints.get().add(experience));
    }
}
