package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * Author: Luca Tirabassi (tirabluc)
 * UserModel class represents the User from the backend.
 */
public class UserModel {
    private final SimpleObjectProperty<BigDecimal> userId;
    private final SimpleStringProperty username;
    private final SimpleStringProperty firstName;
    private final SimpleStringProperty lastName;
    private final SimpleStringProperty phone;
    private final SimpleStringProperty email;
    private final SimpleObjectProperty<WalletModel> wallet;
    private final SimpleListProperty<PrivilegeModel> privileges;
    private final SimpleObjectProperty<BigDecimal> experiencePoints;
    private final SimpleListProperty<BigDecimal> currentTasks;
    private final SimpleListProperty<BigDecimal> organizations;
    private final SimpleObjectProperty<AddressModel> userAddress;


    public UserModel(SimpleObjectProperty<BigDecimal> userId, SimpleStringProperty username, SimpleStringProperty firstName, SimpleStringProperty lastName, SimpleStringProperty phone, SimpleStringProperty email, SimpleObjectProperty<WalletModel> wallet, SimpleListProperty<PrivilegeModel> privileges, SimpleObjectProperty<BigDecimal> experiencePoints, SimpleListProperty<BigDecimal> currentTasks, SimpleListProperty<BigDecimal> organizations, SimpleObjectProperty<AddressModel> userAddress) {
        this.userId = userId;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.wallet = wallet;
        this.privileges = privileges;
        this.experiencePoints = experiencePoints;
        this.currentTasks = currentTasks;
        this.organizations = organizations;
        this.userAddress = userAddress;
    }

    public void setUserAddress(AddressModel userAddress) {
        this.userAddress.set(userAddress);
    }

    public BigDecimal getUserId() {
        return userId.get();
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userId;
    }

    public String getUsername() {
        return username.get();
    }

    public void setUsername(String username) {
        this.username.set(username);
    }

    public SimpleStringProperty usernameProperty() {
        return username;
    }

    public String getFirstName() {
        return firstName.get();
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public SimpleStringProperty firstNameProperty() {
        return firstName;
    }

    public String getLastName() {
        return lastName.get();
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public SimpleStringProperty lastNameProperty() {
        return lastName;
    }

    public String getPhone() {
        return phone.get();
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public SimpleStringProperty phoneProperty() {
        return phone;
    }

    public String getEmail() {
        return email.get();
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public ObservableList<PrivilegeModel> getPrivileges() {
        return privileges.get();
    }

    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.privileges.set(privileges);
    }

    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return privileges;
    }

    public BigDecimal getExperiencePoints() {
        return experiencePoints.get();
    }

    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return experiencePoints;
    }

    /**
     * Adds experience points to the current experience balance.
     *
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.experiencePoints.get().add(experience);
    }

    public ObservableList<BigDecimal> getCurrentTasks() {
        return currentTasks.get();
    }

    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return currentTasks;
    }

    public WalletModel getWallet() {
        return wallet.get();
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
    }

    public ObservableList<BigDecimal> getOrganizations() {
        return organizations.get();
    }

    public SimpleListProperty<BigDecimal> organizationsProperty() {
        return organizations;
    }

    public AddressModel getUserAddress() {
        return userAddress.get();
    }

    public SimpleObjectProperty<AddressModel> userAddressProperty() {
        return userAddress;
    }
}
