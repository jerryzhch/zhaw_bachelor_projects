package ch.zhaw.it.pm2.taskhunter.mvc.models.users.usercriterias;

import ch.zhaw.it.pm2.taskhunter.mvc.models.wallets.WalletModel;

import java.math.BigDecimal;

/**
 * UserObjectCriteria object bundling all the Object types informations from the user.
 *
 * @author Tirabassi, Luca (tirabluc)
 */
public class UserObjectCriteria {

    private final BigDecimal userId;
    private final BigDecimal experiencePoints;
    private final WalletModel wallet;

    public UserObjectCriteria(BigDecimal userId, BigDecimal experiencePoints, WalletModel wallet) {
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.wallet = wallet;
    }

    public BigDecimal getUserId() {
        return userId;
    }

    public BigDecimal getExperiencePoints() {
        return experiencePoints;
    }

    public WalletModel getWallet() {
        return wallet;
    }

}
