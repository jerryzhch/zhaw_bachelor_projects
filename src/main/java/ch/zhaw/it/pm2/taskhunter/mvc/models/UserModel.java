package ch.zhaw.it.pm2.taskhunter.mvc.models;

import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;

import java.math.BigDecimal;

/**
 * @author: Tirabassi, Luca (tirabluc)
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

    /*
    * The getter methods.
    * */
    public BigDecimal getUserId() {
        return userId.get();
    }

    public String getUsername() {
        return username.get();
    }

    public String getFirstName() {
        return firstName.get();
    }

    public String getLastName() {
        return lastName.get();
    }

    public String getPhone() {
        return phone.get();
    }

    public String getEmail() {
        return email.get();
    }

    public WalletModel getWallet() {
        return wallet.get();
    }

    public ObservableList<BigDecimal> getCurrentTasks() {
        return currentTasks.get();
    }

    public BigDecimal getExperiencePoints() {
        return experiencePoints.get();
    }

    public ObservableList<BigDecimal> getOrganizations() {
        return organizations.get();
    }

    public AddressModel getUserAddress() {
        return userAddress.get();
    }

    public ObservableList<PrivilegeModel> getPrivileges() {
        return privileges.get();
    }

    /*
    * The properties.
    * */
    public SimpleStringProperty usernameProperty() {
        return username;
    }

    public SimpleStringProperty firstNameProperty() {
        return firstName;
    }

    public SimpleStringProperty phoneProperty() {
        return phone;
    }

    public SimpleStringProperty lastNameProperty() {
        return lastName;
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public SimpleObjectProperty<BigDecimal> userIdProperty() {
        return userId;
    }

    public SimpleObjectProperty<WalletModel> walletProperty() {
        return wallet;
    }

    public SimpleListProperty<PrivilegeModel> privilegesProperty() {
        return privileges;
    }

    public SimpleObjectProperty<BigDecimal> experiencePointsProperty() {
        return experiencePoints;
    }

    public SimpleListProperty<BigDecimal> currentTasksProperty() {
        return currentTasks;
    }

    public SimpleListProperty<BigDecimal> organizationsProperty() {
        return organizations;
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

    public void setUsername(String username) {
        this.username.set(username);
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public void setWallet(WalletModel wallet) {
        this.wallet.set(wallet);
    }

    public void setPrivileges(ObservableList<PrivilegeModel> privileges) {
        this.privileges.set(privileges);
    }

    public void setExperiencePoints(BigDecimal experiencePoints) {
        this.experiencePoints.set(experiencePoints);
    }

    public void setCurrentTasks(ObservableList<BigDecimal> currentTasks) {
        this.currentTasks.set(currentTasks);
    }

    public void setOrganizations(ObservableList<BigDecimal> organizations) {
        this.organizations.set(organizations);
    }

    public void setUserAddress(AddressModel userAddress) {
        this.userAddress.set(userAddress);
    }

    /**
     * Adds experience points to the current experience balance.
     *
     * @param experience to be added
     */
    public void addExperience(BigDecimal experience) {
        this.experiencePoints.get().add(experience);
    }

}
