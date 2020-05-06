package ch.zhaw.it.pm2.taskhunter.mvc.models;

import java.math.BigDecimal;

public class UserObjectCriterias {

    private final BigDecimal userId;
    private final BigDecimal experiencePoints;
    private final WalletModel wallet;
    private final AddressModel address;

    public UserObjectCriterias(BigDecimal userId, BigDecimal experiencePoints, WalletModel wallet, AddressModel address) {
        this.userId = userId;
        this.experiencePoints = experiencePoints;
        this.wallet = wallet;
        this.address = address;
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

    public AddressModel getAddress() {
        return address;
    }
}
